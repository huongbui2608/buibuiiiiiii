package vn.edu.quanlyquy.service;

import vn.edu.quanlyquy.dto.DangKyForm_24133026;
import vn.edu.quanlyquy.dto.ProfileForm_24133026;
import vn.edu.quanlyquy.entity.TaiKhoan_24133026;

import java.util.List;
import java.util.Optional;

public interface TaiKhoanService_24133026 {

    /** Đăng ký tài khoản USER mới. */
    TaiKhoan_24133026 dangKy(DangKyForm_24133026 form);

    /** Kiểm tra tên đăng nhập và mật khẩu; rỗng nếu sai. */
    Optional<TaiKhoan_24133026> dangNhap(String tenDangNhap, String matKhau);

    TaiKhoan_24133026 layTheoId(Long id);

    TaiKhoan_24133026 capNhatProfile(Long id, ProfileForm_24133026 form);

    /** Danh sách tài khoản vai trò USER. */
    List<TaiKhoan_24133026> layDanhSachThanhVien();
}
