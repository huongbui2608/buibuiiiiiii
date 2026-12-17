package vn.edu.quanlyquy.controller.admin;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import vn.edu.quanlyquy.entity.Category_24133026;
import vn.edu.quanlyquy.entity.LoaiCategory_24133026;
import vn.edu.quanlyquy.exception.NghiepVuException_24133026;
import vn.edu.quanlyquy.service.CategoryService_24133026;

/**
 * Câu 5: Admin quản lý CRUD bảng Category; tìm theo tên hoặc mã; 10 dòng/trang.
 */
@Controller
public class AdminCategoryController_24133026 {

    private final CategoryService_24133026 categoryService;

    public AdminCategoryController_24133026(CategoryService_24133026 categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/admin/categories")
    public String danhSach(@RequestParam(defaultValue = "") String tuKhoa,
                           @RequestParam(defaultValue = "1") int trang,
                           Model model) {
        model.addAttribute("trangDuLieu", categoryService.timKiem(tuKhoa, trang));
        model.addAttribute("tuKhoa", tuKhoa);
        return "admin/category-list";
    }

    @GetMapping("/admin/categories/{id}")
    public String chiTiet(@PathVariable Long id, Model model) {
        model.addAttribute("category", categoryService.layTheoId(id));
        model.addAttribute("soNhiemVu", categoryService.demNhiemVu(id));
        return "admin/category-chi-tiet";
    }

    @GetMapping("/admin/categories/moi")
    public String formTao(Model model) {
        model.addAttribute("category", new Category_24133026());
        return moForm(model, false);
    }

    @PostMapping("/admin/categories/moi")
    public String tao(@Valid @ModelAttribute("category") Category_24133026 category, BindingResult loi,
                      Model model, RedirectAttributes ra) {
        if (loi.hasErrors()) {
            return moForm(model, false);
        }
        try {
            Category_24133026 c = categoryService.tao(category);
            ra.addFlashAttribute("thongBao", "Đã thêm category " + c.getMaCategory() + ".");
            return "redirect:/admin/categories";
        } catch (NghiepVuException_24133026 e) {
            loi.rejectValue(e.getTruong(), "nghiepVu", e.getMessage());
            return moForm(model, false);
        }
    }

    @GetMapping("/admin/categories/{id}/sua")
    public String formSua(@PathVariable Long id, Model model) {
        model.addAttribute("category", categoryService.layTheoId(id));
        return moForm(model, true);
    }

    @PostMapping("/admin/categories/{id}/sua")
    public String sua(@PathVariable Long id,
                      @Valid @ModelAttribute("category") Category_24133026 category, BindingResult loi,
                      Model model, RedirectAttributes ra) {
        category.setId(id);
        if (loi.hasErrors()) {
            return moForm(model, true);
        }
        try {
            Category_24133026 c = categoryService.capNhat(id, category);
            ra.addFlashAttribute("thongBao", "Đã cập nhật category " + c.getMaCategory() + ".");
            return "redirect:/admin/categories";
        } catch (NghiepVuException_24133026 e) {
            loi.rejectValue(e.getTruong(), "nghiepVu", e.getMessage());
            return moForm(model, true);
        }
    }

    @PostMapping("/admin/categories/{id}/xoa")
    public String xoa(@PathVariable Long id, RedirectAttributes ra) {
        try {
            categoryService.xoa(id);
            ra.addFlashAttribute("thongBao", "Đã xóa category.");
        } catch (NghiepVuException_24133026 e) {
            ra.addFlashAttribute("loi", e.getMessage());
        }
        return "redirect:/admin/categories";
    }

    private String moForm(Model model, boolean laSua) {
        model.addAttribute("dsLoai", LoaiCategory_24133026.values());
        model.addAttribute("laSua", laSua);
        return "admin/category-form";
    }
}
