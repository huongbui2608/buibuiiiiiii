package vn.edu.quanlyquy.service.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import vn.edu.quanlyquy.dto.DangKyForm_24133026;
import vn.edu.quanlyquy.dto.ProfileForm_24133026;
import vn.edu.quanlyquy.entity.TaiKhoan_24133026;
import vn.edu.quanlyquy.entity.VaiTro_24133026;
import vn.edu.quanlyquy.exception.KhongTimThayException_24133026;
import vn.edu.quanlyquy.exception.NghiepVuException_24133026;
import vn.edu.quanlyquy.repository.TaiKhoanRepository_24133026;
import vn.edu.quanlyquy.service.TaiKhoanService_24133026;

import java.util.List;
import java.util.Optional;

@Service
public class TaiKhoanServiceImpl_24133026 implements TaiKhoanService_24133026 {

    private final TaiKhoanRepository_24133026 taiKhoanRepository;
    private final PasswordEncoder passwordEncoder;

    public TaiKhoanServiceImpl_24133026(TaiKhoanRepository_24133026 taiKhoanRepository,
                                        PasswordEncoder passwordEncoder) {
        this.taiKhoanRepository = taiKhoanRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public TaiKhoan_24133026 dangKy(DangKyForm_24133026 form) {
        String tenDangNhap = form.getTenDangNhap().trim();
        String email = form.getEmail().trim();
        if (!form.getMatKhau().equals(form.getNhapLaiMatKhau())) {
            throw new NghiepVuException_24133026("nhapLaiMatKhau", "Mật khẩu nhập lại không khớp");
        }
        if (taiKhoanRepository.existsByTenDangNhap(tenDangNhap)) {
            throw new NghiepVuException_24133026("tenDangNhap", "Tên đăng nhập đã tồn tại");
        }
        if (taiKhoanRepository.existsByEmailIgnoreCase(email)) {
            throw new NghiepVuException_24133026("email", "Email đã được sử dụng");
        }
        TaiKhoan_24133026 tk = new TaiKhoan_24133026(
                tenDangNhap,
                passwordEncoder.encode(form.getMatKhau()),
                form.getHoTen().trim(),
                email,
                StringUtils.hasText(form.getSoDienThoai()) ? form.getSoDienThoai().trim() : null,
                VaiTro_24133026.USER);
        return taiKhoanRepository.save(tk);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TaiKhoan_24133026> dangNhap(String tenDangNhap, String matKhau) {
        if (!StringUtils.hasText(tenDangNhap) || matKhau == null) {
            return Optional.empty();
        }
        return taiKhoanRepository.findByTenDangNhap(tenDangNhap.trim())
                .filter(tk -> passwordEncoder.matches(matKhau, tk.getMatKhau()));
    }

    @Override
    @Transactional(readOnly = true)
    public TaiKhoan_24133026 layTheoId(Long id) {
        return taiKhoanRepository.findById(id)
                .orElseThrow(() -> new KhongTimThayException_24133026("Không tìm thấy tài khoản " + id));
    }

    @Override
    @Transactional
    public TaiKhoan_24133026 capNhatProfile(Long id, ProfileForm_24133026 form) {
        TaiKhoan_24133026 tk = layTheoId(id);
        String email = form.getEmail().trim();
        if (taiKhoanRepository.existsByEmailIgnoreCaseAndIdNot(email, id)) {
            throw new NghiepVuException_24133026("email", "Email đã được sử dụng");
        }
        if (StringUtils.hasText(form.getMatKhauMoi())) {
            if (form.getMatKhauHienTai() == null || !passwordEncoder.matches(form.getMatKhauHienTai(), tk.getMatKhau())) {
                throw new NghiepVuException_24133026("matKhauHienTai", "Mật khẩu hiện tại không đúng");
            }
            tk.setMatKhau(passwordEncoder.encode(form.getMatKhauMoi()));
        }
        tk.setHoTen(form.getHoTen().trim());
        tk.setEmail(email);
        tk.setSoDienThoai(StringUtils.hasText(form.getSoDienThoai()) ? form.getSoDienThoai().trim() : null);
        return taiKhoanRepository.save(tk);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaiKhoan_24133026> layDanhSachThanhVien() {
        return taiKhoanRepository.findByVaiTroOrderByHoTenAsc(VaiTro_24133026.USER);
    }
}
