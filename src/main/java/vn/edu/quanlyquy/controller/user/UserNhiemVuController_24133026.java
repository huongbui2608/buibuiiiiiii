package vn.edu.quanlyquy.controller.user;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import vn.edu.quanlyquy.dto.ProjectForm_24133026;
import vn.edu.quanlyquy.dto.TaiKhoanSession_24133026;
import vn.edu.quanlyquy.entity.Project_24133026;
import vn.edu.quanlyquy.exception.MinhChungKhongHopLeException_24133026;
import vn.edu.quanlyquy.exception.NghiepVuException_24133026;
import vn.edu.quanlyquy.service.CategoryService_24133026;
import vn.edu.quanlyquy.service.ProjectService_24133026;

/**
 * Nhiệm vụ của User: khai báo (kèm hình minh chứng), xem chi tiết (Câu 4), sửa, xóa.
 */
@Controller
public class UserNhiemVuController_24133026 {

    private final ProjectService_24133026 projectService;
    private final CategoryService_24133026 categoryService;

    public UserNhiemVuController_24133026(ProjectService_24133026 projectService,
                                          CategoryService_24133026 categoryService) {
        this.projectService = projectService;
        this.categoryService = categoryService;
    }

    /** Câu 4: trang chi tiết 01 nhiệm vụ, kèm hình minh chứng lưu trong thư mục web /minhchung. */
    @GetMapping("/user/nhiem-vu/{id}")
    public String chiTiet(@SessionAttribute(TaiKhoanSession_24133026.KHOA_SESSION) TaiKhoanSession_24133026 nguoiDung,
                          @PathVariable Long id, Model model) {
        model.addAttribute("nhiemVu", projectService.layCuaUser(nguoiDung.getId(), id));
        return "user/nhiem-vu-chi-tiet";
    }

    @GetMapping("/user/nhiem-vu/moi")
    public String formKhaiBao(Model model) {
        model.addAttribute("form", new ProjectForm_24133026());
        return moForm(model, null);
    }

    @PostMapping("/user/nhiem-vu/moi")
    public String khaiBao(@SessionAttribute(TaiKhoanSession_24133026.KHOA_SESSION) TaiKhoanSession_24133026 nguoiDung,
                          @Valid @ModelAttribute("form") ProjectForm_24133026 form, BindingResult loi,
                          Model model, RedirectAttributes ra) {
        if (form.getHinhMinhChung() == null || form.getHinhMinhChung().isEmpty()) {
            loi.rejectValue("hinhMinhChung", "batBuoc", "Vui lòng chọn hình minh chứng");
        }
        if (loi.hasErrors()) {
            return moForm(model, null);
        }
        try {
            Project_24133026 p = projectService.userKhaiBao(nguoiDung.getId(), form);
            ra.addFlashAttribute("thongBao", "Đã khai báo nhiệm vụ " + p.getMaProject() + ", đang chờ admin duyệt.");
            return "redirect:/user/nhiem-vu/" + p.getId();
        } catch (MinhChungKhongHopLeException_24133026 e) {
            loi.rejectValue("hinhMinhChung", "khongHopLe", e.getMessage());
        } catch (NghiepVuException_24133026 e) {
            loi.rejectValue(e.getTruong(), "nghiepVu", e.getMessage());
        }
        return moForm(model, null);
    }

    @GetMapping("/user/nhiem-vu/{id}/sua")
    public String formSua(@SessionAttribute(TaiKhoanSession_24133026.KHOA_SESSION) TaiKhoanSession_24133026 nguoiDung,
                          @PathVariable Long id, Model model, RedirectAttributes ra) {
        Project_24133026 p = projectService.layCuaUser(nguoiDung.getId(), id);
        if (!p.isChoPhepUserSua()) {
            ra.addFlashAttribute("loi", "Nhiệm vụ đã được duyệt, không thể sửa.");
            return "redirect:/user/nhiem-vu/" + id;
        }
        model.addAttribute("form", ProjectForm_24133026.tu(p));
        return moForm(model, p);
    }

    @PostMapping("/user/nhiem-vu/{id}/sua")
    public String sua(@SessionAttribute(TaiKhoanSession_24133026.KHOA_SESSION) TaiKhoanSession_24133026 nguoiDung,
                      @PathVariable Long id,
                      @Valid @ModelAttribute("form") ProjectForm_24133026 form, BindingResult loi,
                      Model model, RedirectAttributes ra) {
        Project_24133026 p = projectService.layCuaUser(nguoiDung.getId(), id);
        if (loi.hasErrors()) {
            return moForm(model, p);
        }
        try {
            projectService.userCapNhat(nguoiDung.getId(), id, form);
            ra.addFlashAttribute("thongBao", "Đã cập nhật nhiệm vụ, đang chờ admin duyệt lại.");
            return "redirect:/user/nhiem-vu/" + id;
        } catch (MinhChungKhongHopLeException_24133026 e) {
            loi.rejectValue("hinhMinhChung", "khongHopLe", e.getMessage());
        } catch (NghiepVuException_24133026 e) {
            loi.rejectValue(e.getTruong(), "nghiepVu", e.getMessage());
        }
        return moForm(model, p);
    }

    @PostMapping("/user/nhiem-vu/{id}/xoa")
    public String xoa(@SessionAttribute(TaiKhoanSession_24133026.KHOA_SESSION) TaiKhoanSession_24133026 nguoiDung,
                      @PathVariable Long id, RedirectAttributes ra) {
        try {
            projectService.userXoa(nguoiDung.getId(), id);
            ra.addFlashAttribute("thongBao", "Đã xóa nhiệm vụ.");
            return "redirect:/user/dashboard";
        } catch (NghiepVuException_24133026 e) {
            ra.addFlashAttribute("loi", e.getMessage());
            return "redirect:/user/nhiem-vu/" + id;
        }
    }

    private String moForm(Model model, Project_24133026 nhiemVu) {
        model.addAttribute("dsCategory", categoryService.layTatCa());
        model.addAttribute("nhiemVu", nhiemVu);
        return "user/nhiem-vu-form";
    }
}
