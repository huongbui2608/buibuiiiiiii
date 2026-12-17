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
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import vn.edu.quanlyquy.dto.ProjectForm_24133026;
import vn.edu.quanlyquy.dto.TaiKhoanSession_24133026;
import vn.edu.quanlyquy.entity.Project_24133026;
import vn.edu.quanlyquy.entity.TrangThaiDuyet_24133026;
import vn.edu.quanlyquy.exception.MinhChungKhongHopLeException_24133026;
import vn.edu.quanlyquy.exception.NghiepVuException_24133026;
import vn.edu.quanlyquy.service.CategoryService_24133026;
import vn.edu.quanlyquy.service.ProjectService_24133026;
import vn.edu.quanlyquy.service.TaiKhoanService_24133026;

/**
 * Câu 5: Admin duyệt nhiệm vụ user đã khai báo và quản lý CRUD bảng Project
 * (xem, duyệt, từ chối có lý do, thêm, sửa, xóa); tìm theo tên hoặc mã; 10 nhiệm vụ/trang.
 */
@Controller
public class AdminProjectController_24133026 {

    private final ProjectService_24133026 projectService;
    private final CategoryService_24133026 categoryService;
    private final TaiKhoanService_24133026 taiKhoanService;

    public AdminProjectController_24133026(ProjectService_24133026 projectService,
                                           CategoryService_24133026 categoryService,
                                           TaiKhoanService_24133026 taiKhoanService) {
        this.projectService = projectService;
        this.categoryService = categoryService;
        this.taiKhoanService = taiKhoanService;
    }

    @GetMapping("/admin/projects")
    public String danhSach(@RequestParam(defaultValue = "") String tuKhoa,
                           @RequestParam(defaultValue = "") String trangThai,
                           @RequestParam(defaultValue = "1") int trang,
                           Model model) {
        TrangThaiDuyet_24133026 tt = docTrangThai(trangThai);
        model.addAttribute("trangDuLieu", projectService.timKiem(tuKhoa, tt, trang));
        model.addAttribute("tuKhoa", tuKhoa);
        model.addAttribute("trangThai", tt == null ? "" : tt.name());
        model.addAttribute("dsTrangThai", TrangThaiDuyet_24133026.values());
        return "admin/project-list";
    }

    /** Xem chi tiết nhiệm vụ (kèm hình minh chứng) để duyệt / từ chối. */
    @GetMapping("/admin/projects/{id}")
    public String chiTiet(@PathVariable Long id, Model model) {
        model.addAttribute("nhiemVu", projectService.layTheoId(id));
        return "admin/project-chi-tiet";
    }

    @PostMapping("/admin/projects/{id}/duyet")
    public String duyet(@SessionAttribute(TaiKhoanSession_24133026.KHOA_SESSION) TaiKhoanSession_24133026 admin,
                        @PathVariable Long id, RedirectAttributes ra) {
        try {
            Project_24133026 p = projectService.duyet(id, admin.getId());
            ra.addFlashAttribute("thongBao", "Đã duyệt nhiệm vụ " + p.getMaProject() + ".");
        } catch (NghiepVuException_24133026 e) {
            ra.addFlashAttribute("loi", e.getMessage());
        }
        return "redirect:/admin/projects/" + id;
    }

    @PostMapping("/admin/projects/{id}/tu-choi")
    public String tuChoi(@SessionAttribute(TaiKhoanSession_24133026.KHOA_SESSION) TaiKhoanSession_24133026 admin,
                         @PathVariable Long id,
                         @RequestParam(defaultValue = "") String lyDo,
                         RedirectAttributes ra) {
        try {
            Project_24133026 p = projectService.tuChoi(id, admin.getId(), lyDo);
            ra.addFlashAttribute("thongBao", "Đã từ chối nhiệm vụ " + p.getMaProject() + ".");
        } catch (NghiepVuException_24133026 e) {
            ra.addFlashAttribute("loi", e.getMessage());
            ra.addFlashAttribute("lyDoDaNhap", lyDo);
        }
        return "redirect:/admin/projects/" + id;
    }

    @GetMapping("/admin/projects/moi")
    public String formTao(Model model) {
        model.addAttribute("form", new ProjectForm_24133026());
        return moForm(model, null);
    }

    @PostMapping("/admin/projects/moi")
    public String tao(@SessionAttribute(TaiKhoanSession_24133026.KHOA_SESSION) TaiKhoanSession_24133026 admin,
                      @Valid @ModelAttribute("form") ProjectForm_24133026 form, BindingResult loi,
                      Model model, RedirectAttributes ra) {
        if (form.getNguoiKhaiBaoId() == null) {
            loi.rejectValue("nguoiKhaiBaoId", "batBuoc", "Vui lòng chọn thành viên");
        }
        if (form.getHinhMinhChung() == null || form.getHinhMinhChung().isEmpty()) {
            loi.rejectValue("hinhMinhChung", "batBuoc", "Vui lòng chọn hình minh chứng");
        }
        if (loi.hasErrors()) {
            return moForm(model, null);
        }
        try {
            Project_24133026 p = projectService.adminTao(admin.getId(), form);
            ra.addFlashAttribute("thongBao", "Đã thêm nhiệm vụ " + p.getMaProject() + ".");
            return "redirect:/admin/projects/" + p.getId();
        } catch (MinhChungKhongHopLeException_24133026 e) {
            loi.rejectValue("hinhMinhChung", "khongHopLe", e.getMessage());
        } catch (NghiepVuException_24133026 e) {
            loi.rejectValue(e.getTruong(), "nghiepVu", e.getMessage());
        }
        return moForm(model, null);
    }

    @GetMapping("/admin/projects/{id}/sua")
    public String formSua(@PathVariable Long id, Model model) {
        Project_24133026 p = projectService.layTheoId(id);
        model.addAttribute("form", ProjectForm_24133026.tu(p));
        return moForm(model, p);
    }

    @PostMapping("/admin/projects/{id}/sua")
    public String sua(@PathVariable Long id,
                      @Valid @ModelAttribute("form") ProjectForm_24133026 form, BindingResult loi,
                      Model model, RedirectAttributes ra) {
        Project_24133026 p = projectService.layTheoId(id);
        if (loi.hasErrors()) {
            return moForm(model, p);
        }
        try {
            projectService.adminCapNhat(id, form);
            ra.addFlashAttribute("thongBao", "Đã cập nhật nhiệm vụ " + p.getMaProject() + ".");
            return "redirect:/admin/projects/" + id;
        } catch (MinhChungKhongHopLeException_24133026 e) {
            loi.rejectValue("hinhMinhChung", "khongHopLe", e.getMessage());
        } catch (NghiepVuException_24133026 e) {
            loi.rejectValue(e.getTruong(), "nghiepVu", e.getMessage());
        }
        return moForm(model, p);
    }

    @PostMapping("/admin/projects/{id}/xoa")
    public String xoa(@PathVariable Long id, RedirectAttributes ra) {
        Project_24133026 p = projectService.layTheoId(id);
        projectService.adminXoa(id);
        ra.addFlashAttribute("thongBao", "Đã xóa nhiệm vụ " + p.getMaProject() + ".");
        return "redirect:/admin/projects";
    }

    private String moForm(Model model, Project_24133026 nhiemVu) {
        model.addAttribute("dsCategory", categoryService.layTatCa());
        model.addAttribute("dsThanhVien", taiKhoanService.layDanhSachThanhVien());
        model.addAttribute("nhiemVu", nhiemVu);
        return "admin/project-form";
    }

    private TrangThaiDuyet_24133026 docTrangThai(String giaTri) {
        if (giaTri == null || giaTri.isBlank()) {
            return null;
        }
        try {
            return TrangThaiDuyet_24133026.valueOf(giaTri.trim());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
