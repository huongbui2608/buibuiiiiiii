package vn.edu.quanlyquy.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import vn.edu.quanlyquy.dto.TaiKhoanSession_24133026;

/**
 * Đưa thông tin dùng chung vào mọi trang:
 * người đăng nhập (cho Header) và Họ tên, MSSV, Mã đề (cho Footer).
 */
@ControllerAdvice
public class ThongTinChungAdvice_24133026 {

    private final String hoTen;
    private final String mssv;
    private final String maDe;

    public ThongTinChungAdvice_24133026(@Value("${app.sinh-vien.ho-ten}") String hoTen,
                                        @Value("${app.sinh-vien.mssv}") String mssv,
                                        @Value("${app.ma-de}") String maDe) {
        this.hoTen = hoTen;
        this.mssv = mssv;
        this.maDe = maDe;
    }

    @ModelAttribute("nguoiDung")
    public TaiKhoanSession_24133026 nguoiDung(HttpServletRequest request) {
        HttpSession session = request.getSession(false); // không tạo session mới cho khách
        return session == null ? null
                : (TaiKhoanSession_24133026) session.getAttribute(TaiKhoanSession_24133026.KHOA_SESSION);
    }

    @ModelAttribute("svHoTen")
    public String svHoTen() {
        return hoTen;
    }

    @ModelAttribute("svMssv")
    public String svMssv() {
        return mssv;
    }

    @ModelAttribute("maDe")
    public String maDe() {
        return maDe;
    }
}
