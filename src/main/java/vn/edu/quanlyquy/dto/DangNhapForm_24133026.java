package vn.edu.quanlyquy.dto;

import jakarta.validation.constraints.NotBlank;

public class DangNhapForm_24133026 {

    @NotBlank(message = "Vui lòng nhập tên đăng nhập")
    private String tenDangNhap;

    @NotBlank(message = "Vui lòng nhập mật khẩu")
    private String matKhau;

    public String getTenDangNhap() { return tenDangNhap; }
    public void setTenDangNhap(String tenDangNhap) { this.tenDangNhap = tenDangNhap; }
    public String getMatKhau() { return matKhau; }
    public void setMatKhau(String matKhau) { this.matKhau = matKhau; }
}
