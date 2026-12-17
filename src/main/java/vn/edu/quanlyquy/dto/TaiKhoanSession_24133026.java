package vn.edu.quanlyquy.dto;

import vn.edu.quanlyquy.entity.TaiKhoan_24133026;
import vn.edu.quanlyquy.entity.VaiTro_24133026;

import java.io.Serializable;

/**
 * Thông tin người đăng nhập được lưu trong HttpSession (không lưu mật khẩu).
 */
public class TaiKhoanSession_24133026 implements Serializable {

    /** Tên thuộc tính trong HttpSession. */
    public static final String KHOA_SESSION = "taiKhoanDangNhap";

    private final Long id;
    private final String tenDangNhap;
    private String hoTen;
    private final VaiTro_24133026 vaiTro;

    public TaiKhoanSession_24133026(Long id, String tenDangNhap, String hoTen, VaiTro_24133026 vaiTro) {
        this.id = id;
        this.tenDangNhap = tenDangNhap;
        this.hoTen = hoTen;
        this.vaiTro = vaiTro;
    }

    public static TaiKhoanSession_24133026 tu(TaiKhoan_24133026 tk) {
        return new TaiKhoanSession_24133026(tk.getId(), tk.getTenDangNhap(), tk.getHoTen(), tk.getVaiTro());
    }

    public boolean isAdmin() {
        return vaiTro == VaiTro_24133026.ADMIN;
    }

    public Long getId() { return id; }
    public String getTenDangNhap() { return tenDangNhap; }
    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    public VaiTro_24133026 getVaiTro() { return vaiTro; }
}
