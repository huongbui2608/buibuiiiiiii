package vn.edu.quanlyquy.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import vn.edu.quanlyquy.dto.ProfileForm_24133026;
import vn.edu.quanlyquy.dto.TaiKhoanSession_24133026;
import vn.edu.quanlyquy.entity.TaiKhoan_24133026;
import vn.edu.quanlyquy.exception.NghiepVuException_24133026;
import vn.edu.quanlyquy.service.TaiKhoanService_24133026;

/**
 * Trang Profile (menu "Đăng nhập/ profile" khi đã đăng nhập) cho cả User và Admin.
 */
@Controller
public class ProfileController_24133026 {

    private final TaiKhoanService_24133026 taiKhoanService;

    public ProfileController_24133026(TaiKhoanService_24133026 taiKhoanService) {
        this.taiKhoanService = taiKhoanService;
    }

    @GetMapping("/profile")
    public String xem(@SessionAttribute(TaiKhoanSession_24133026.KHOA_SESSION) TaiKhoanSession_24133026 nguoiDung, Model model) {
        TaiKhoan_24133026 tk = taiKhoanService.layTheoId(nguoiDung.getId());
        ProfileForm_24133026 form = new ProfileForm_24133026();
        form.setHoTen(tk.getHoTen());
        form.setEmail(tk.getEmail());
        form.setSoDienThoai(tk.getSoDienThoai());
        model.addAttribute("form", form);
        chuanBi(model, tk);
        return "profile";
    }

    @PostMapping("/profile")
    public String capNhat(@SessionAttribute(TaiKhoanSession_24133026.KHOA_SESSION) TaiKhoanSession_24133026 nguoiDung,
                          @Valid @ModelAttribute("form") ProfileForm_24133026 form, BindingResult loi,
                          Model model, RedirectAttributes ra) {
        TaiKhoan_24133026 tk = taiKhoanService.layTheoId(nguoiDung.getId());
        if (loi.hasErrors()) {
            chuanBi(model, tk);
            return "profile";
        }
        try {
            tk = taiKhoanService.capNhatProfile(nguoiDung.getId(), form);
        } catch (NghiepVuException_24133026 e) {
            loi.rejectValue(e.getTruong(), "nghiepVu", e.getMessage());
            chuanBi(model, tk);
            return "profile";
        }
        // Cập nhật lại họ tên đang lưu trong session (đối tượng trong session được dùng chung)
        nguoiDung.setHoTen(tk.getHoTen());
        ra.addFlashAttribute("thongBao", "Đã cập nhật thông tin cá nhân.");
        return "redirect:/profile";
    }

    private void chuanBi(Model model, TaiKhoan_24133026 tk) {
        model.addAttribute("taiKhoan", tk);
        model.addAttribute("layoutTrang", tk.getVaiTro().name().equals("ADMIN")
                ? "layouts/admin-layout" : "layouts/user-layout");
    }
}
