package vn.edu.quanlyquy.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class DangKyForm_24133026 {

    @NotBlank(message = "Vui lòng nhập họ tên")
    @Size(max = 100, message = "Họ tên tối đa 100 ký tự")
    private String hoTen;

    @NotBlank(message = "Vui lòng nhập tên đăng nhập")
    @Pattern(regexp = "^[a-zA-Z0-9_.]{2,50}$", message = "Tên đăng nhập 2-50 ký tự: chữ không dấu, số, '_' hoặc '.'")
    private String tenDangNhap;

    @NotBlank(message = "Vui lòng nhập email")
    @Email(message = "Email không hợp lệ")
    @Size(max = 100, message = "Email tối đa 100 ký tự")
    private String email;

    @Pattern(regexp = "^$|^0\\d{9,10}$", message = "Số điện thoại gồm 10-11 chữ số, bắt đầu bằng 0")
    private String soDienThoai;

    @NotBlank(message = "Vui lòng nhập mật khẩu")
    @Size(min = 6, max = 50, message = "Mật khẩu 6-50 ký tự")
    private String matKhau;

    @NotBlank(message = "Vui lòng nhập lại mật khẩu")
    private String nhapLaiMatKhau;

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    public String getTenDangNhap() { return tenDangNhap; }
    public void setTenDangNhap(String tenDangNhap) { this.tenDangNhap = tenDangNhap; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSoDienThoai() { return soDienThoai; }
    public void setSoDienThoai(String soDienThoai) { this.soDienThoai = soDienThoai; }
    public String getMatKhau() { return matKhau; }
    public void setMatKhau(String matKhau) { this.matKhau = matKhau; }
    public String getNhapLaiMatKhau() { return nhapLaiMatKhau; }
    public void setNhapLaiMatKhau(String nhapLaiMatKhau) { this.nhapLaiMatKhau = nhapLaiMatKhau; }
}
