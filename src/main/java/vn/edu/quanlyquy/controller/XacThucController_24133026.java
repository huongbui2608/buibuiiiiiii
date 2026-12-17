package vn.edu.quanlyquy.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import vn.edu.quanlyquy.dto.DangKyForm_24133026;
import vn.edu.quanlyquy.dto.DangNhapForm_24133026;
import vn.edu.quanlyquy.dto.TaiKhoanSession_24133026;
import vn.edu.quanlyquy.entity.TaiKhoan_24133026;
import vn.edu.quanlyquy.exception.NghiepVuException_24133026;
import vn.edu.quanlyquy.service.TaiKhoanService_24133026;

import java.util.Optional;

/**
 * Câu 2: Đăng ký, Đăng nhập, Đăng xuất sử dụng HttpSession.
 */
@Controller
public class XacThucController_24133026 {

    private final TaiKhoanService_24133026 taiKhoanService;

    public XacThucController_24133026(TaiKhoanService_24133026 taiKhoanService) {
        this.taiKhoanService = taiKhoanService;
    }

    // ---------- Đăng ký ----------

    @GetMapping("/dang-ky")
    public String formDangKy(Model model, @SessionAttribute(name = TaiKhoanSession_24133026.KHOA_SESSION, required = false) TaiKhoanSession_24133026 nguoiDung) {
        if (nguoiDung != null) {
            return trangChuTheoVaiTro(nguoiDung);
        }
        model.addAttribute("form", new DangKyForm_24133026());
        return "auth/dang-ky";
    }

    @PostMapping("/dang-ky")
    public String dangKy(@Valid @ModelAttribute("form") DangKyForm_24133026 form, BindingResult loi,
                         RedirectAttributes ra) {
        if (!loi.hasFieldErrors("nhapLaiMatKhau") && form.getMatKhau() != null
                && !form.getMatKhau().equals(form.getNhapLaiMatKhau())) {
            loi.rejectValue("nhapLaiMatKhau", "khongKhop", "Mật khẩu nhập lại không khớp");
        }
        if (loi.hasErrors()) {
            return "auth/dang-ky";
        }
        try {
            taiKhoanService.dangKy(form);
        } catch (NghiepVuException_24133026 e) {
            loi.rejectValue(e.getTruong(), "nghiepVu", e.getMessage());
            return "auth/dang-ky";
        }
        ra.addFlashAttribute("thongBao", "Đăng ký thành công. Mời bạn đăng nhập.");
        ra.addFlashAttribute("tenDangNhapVuaDangKy", form.getTenDangNhap().trim());
        return "redirect:/dang-nhap";
    }

    // ---------- Đăng nhập ----------

    @GetMapping("/dang-nhap")
    public String formDangNhap(Model model, @SessionAttribute(name = TaiKhoanSession_24133026.KHOA_SESSION, required = false) TaiKhoanSession_24133026 nguoiDung) {
        if (nguoiDung != null) {
            return trangChuTheoVaiTro(nguoiDung);
        }
        DangNhapForm_24133026 form = new DangNhapForm_24133026();
        Object tenVuaDangKy = model.getAttribute("tenDangNhapVuaDangKy");
        if (tenVuaDangKy != null) {
            form.setTenDangNhap(tenVuaDangKy.toString());
        }
        model.addAttribute("form", form);
        return "auth/dang-nhap";
    }

    /**
     * Đăng nhập thành công: lưu tài khoản vào Session rồi vào trang chủ (Dashboard) của User
     * (admin vào trang chủ Admin). Sai thông tin: quay lại trang đăng nhập kèm thông báo lỗi.
     */
    @PostMapping("/dang-nhap")
    public String dangNhap(@Valid @ModelAttribute("form") DangNhapForm_24133026 form, BindingResult loi,
                           HttpServletRequest request, Model model) {
        if (loi.hasErrors()) {
            return "auth/dang-nhap";
        }
        Optional<TaiKhoan_24133026> tk = taiKhoanService.dangNhap(form.getTenDangNhap(), form.getMatKhau());
        if (tk.isEmpty()) {
            model.addAttribute("loi", "Tên đăng nhập hoặc mật khẩu không đúng.");
            form.setMatKhau(null);
            return "auth/dang-nhap";
        }

        // Tạo session mới sau khi đăng nhập (chống session fixation)
        HttpSession cu = request.getSession(false);
        if (cu != null) {
            cu.invalidate();
        }
        HttpSession session = request.getSession(true);
        TaiKhoanSession_24133026 thongTin = TaiKhoanSession_24133026.tu(tk.get());
        session.setAttribute(TaiKhoanSession_24133026.KHOA_SESSION, thongTin);
        return trangChuTheoVaiTro(thongTin);
    }

    // ---------- Đăng xuất ----------

    @PostMapping("/dang-xuat")
    public String dangXuat(HttpServletRequest request, RedirectAttributes ra) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        ra.addFlashAttribute("thongBao", "Bạn đã đăng xuất.");
        return "redirect:/dang-nhap";
    }

    private String trangChuTheoVaiTro(TaiKhoanSession_24133026 tk) {
        return tk.isAdmin() ? "redirect:/admin/dashboard" : "redirect:/user/dashboard";
    }
}
