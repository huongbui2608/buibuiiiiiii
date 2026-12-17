package vn.edu.quanlyquy.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.quanlyquy.entity.Category_24133026;
import vn.edu.quanlyquy.entity.LoaiCategory_24133026;
import vn.edu.quanlyquy.entity.Project_24133026;
import vn.edu.quanlyquy.entity.TaiKhoan_24133026;
import vn.edu.quanlyquy.entity.TrangThaiDuyet_24133026;
import vn.edu.quanlyquy.entity.VaiTro_24133026;
import vn.edu.quanlyquy.repository.CategoryRepository_24133026;
import vn.edu.quanlyquy.repository.ProjectRepository_24133026;
import vn.edu.quanlyquy.repository.TaiKhoanRepository_24133026;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

/**
 * Nạp dữ liệu mẫu khi database còn trống.
 * Hình minh chứng mẫu nằm sẵn trong thư mục web uploads/minhchung.
 *
 * Tài khoản mẫu: admin/admin123 (ADMIN); an, binh, chau / 123456 (USER).
 */
@Component
public class KhoiTaoDuLieu_24133026 implements CommandLineRunner {

    private static final TrangThaiDuyet_24133026 CHO = TrangThaiDuyet_24133026.CHO_DUYET;
    private static final TrangThaiDuyet_24133026 DUYET = TrangThaiDuyet_24133026.DA_DUYET;
    private static final TrangThaiDuyet_24133026 TU_CHOI = TrangThaiDuyet_24133026.TU_CHOI;

    private final TaiKhoanRepository_24133026 taiKhoanRepository;
    private final CategoryRepository_24133026 categoryRepository;
    private final ProjectRepository_24133026 projectRepository;
    private final PasswordEncoder passwordEncoder;

    public KhoiTaoDuLieu_24133026(TaiKhoanRepository_24133026 taiKhoanRepository,
                                  CategoryRepository_24133026 categoryRepository,
                                  ProjectRepository_24133026 projectRepository,
                                  PasswordEncoder passwordEncoder) {
        this.taiKhoanRepository = taiKhoanRepository;
        this.categoryRepository = categoryRepository;
        this.projectRepository = projectRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (taiKhoanRepository.count() > 0) {
            return;
        }

        TaiKhoan_24133026 admin = taiKhoan("admin", "admin123", "Quản trị viên quỹ lớp", "admin@quylop.example.com",
                "0900000000", VaiTro_24133026.ADMIN);
        TaiKhoan_24133026 an = taiKhoan("an", "123456", "Nguyễn Văn An", "an@quylop.example.com",
                "0911111111", VaiTro_24133026.USER);
        TaiKhoan_24133026 binh = taiKhoan("binh", "123456", "Trần Thị Bình", "binh@quylop.example.com",
                "0922222222", VaiTro_24133026.USER);
        TaiKhoan_24133026 chau = taiKhoan("chau", "123456", "Lê Minh Châu", "chau@quylop.example.com",
                "0933333333", VaiTro_24133026.USER);

        Map<String, Category_24133026> cat = new HashMap<>();
        cat.put("QL-THANG", category("QL-THANG", "Đóng quỹ lớp hàng tháng", LoaiCategory_24133026.THU,
                "Mỗi thành viên đóng 50.000 VND/tháng trước ngày 10."));
        cat.put("QL-SUKIEN", category("QL-SUKIEN", "Đóng góp sự kiện", LoaiCategory_24133026.THU,
                "Đóng góp cho dã ngoại, liên hoan, hoạt động ngoại khóa."));
        cat.put("TAITRO", category("TAITRO", "Tài trợ, ủng hộ", LoaiCategory_24133026.THU,
                "Khoản ủng hộ từ cựu sinh viên, nhà tài trợ."));
        cat.put("CHI-HOATDONG", category("CHI-HOATDONG", "Chi hoạt động lớp", LoaiCategory_24133026.CHI,
                "Chi cho buổi sinh hoạt lớp, nước uống, trang trí."));
        cat.put("CHI-VPP", category("CHI-VPP", "Chi văn phòng phẩm", LoaiCategory_24133026.CHI,
                "Giấy, bút, in ấn tài liệu chung của lớp."));
        cat.put("CHI-KHENTHUONG", category("CHI-KHENTHUONG", "Chi khen thưởng, quà tặng", LoaiCategory_24133026.CHI,
                "Quà sinh nhật, khen thưởng thành viên."));

        // Thành viên An
        nhiemVu(an, cat.get("QL-THANG"), "Đóng quỹ lớp tháng 1 năm 2026", 50_000, "2026-01-05", DUYET, null, "bl-an-2026-01.png", admin);
        nhiemVu(an, cat.get("QL-THANG"), "Đóng quỹ lớp tháng 2 năm 2026", 50_000, "2026-02-04", DUYET, null, "bl-an-2026-02.png", admin);
        nhiemVu(an, cat.get("QL-THANG"), "Đóng quỹ lớp tháng 3 năm 2026", 50_000, "2026-03-06", DUYET, null, "bl-an-2026-03.png", admin);
        nhiemVu(an, cat.get("QL-THANG"), "Đóng quỹ lớp tháng 4 năm 2026", 50_000, "2026-04-03", TU_CHOI,
                "Biên lai không có nội dung chuyển khoản, vui lòng tải lại biên lai đầy đủ.", "bl-an-2026-04.png", admin);
        nhiemVu(an, cat.get("QL-THANG"), "Đóng quỹ lớp tháng 5 năm 2026", 50_000, "2026-05-05", CHO, null, "bl-an-2026-05.png", null);
        nhiemVu(an, cat.get("QL-SUKIEN"), "Đóng góp dã ngoại cuối học kỳ", 200_000, "2026-05-20", CHO, null, "bl-an-dangoai.png", null);

        // Thành viên Bình (kiêm thủ quỹ, khai báo các khoản chi)
        nhiemVu(binh, cat.get("QL-THANG"), "Đóng quỹ lớp tháng 1 năm 2026", 50_000, "2026-01-06", DUYET, null, "bl-binh-2026-01.png", admin);
        nhiemVu(binh, cat.get("QL-THANG"), "Đóng quỹ lớp tháng 2 năm 2026", 50_000, "2026-02-07", DUYET, null, "bl-binh-2026-02.png", admin);
        nhiemVu(binh, cat.get("QL-THANG"), "Đóng quỹ lớp tháng 3 năm 2026", 50_000, "2026-03-05", CHO, null, "bl-binh-2026-03.png", null);
        nhiemVu(binh, cat.get("CHI-HOATDONG"), "Chi mua nước uống buổi sinh hoạt lớp", 120_000, "2026-01-15", DUYET, null, "hd-nuoc-2026-01.png", admin);
        nhiemVu(binh, cat.get("CHI-VPP"), "Chi mua giấy, bút cho lớp", 85_000, "2026-02-20", DUYET, null, "hd-vpp-2026-02.png", admin);
        nhiemVu(binh, cat.get("CHI-KHENTHUONG"), "Chi quà sinh nhật thành viên tháng 3", 150_000, "2026-03-25", CHO, null, "hd-qua-2026-03.png", null);

        // Thành viên Châu
        nhiemVu(chau, cat.get("QL-THANG"), "Đóng quỹ lớp tháng 1 năm 2026", 50_000, "2026-01-08", DUYET, null, "bl-chau-2026-01.png", admin);
        nhiemVu(chau, cat.get("QL-THANG"), "Đóng quỹ lớp tháng 2 năm 2026", 50_000, "2026-02-09", CHO, null, "bl-chau-2026-02.png", null);
        nhiemVu(chau, cat.get("QL-THANG"), "Đóng quỹ lớp tháng 3 năm 2026", 50_000, "2026-03-10", TU_CHOI,
                "Số tiền trên biên lai (30.000 VND) không khớp với số tiền khai báo (50.000 VND).", "bl-chau-2026-03.png", admin);
        nhiemVu(chau, cat.get("QL-SUKIEN"), "Đóng góp dã ngoại cuối học kỳ", 200_000, "2026-05-21", CHO, null, "bl-chau-dangoai.png", null);
    }

    private TaiKhoan_24133026 taiKhoan(String ten, String matKhau, String hoTen, String email, String sdt,
                                       VaiTro_24133026 vaiTro) {
        return taiKhoanRepository.save(new TaiKhoan_24133026(ten, passwordEncoder.encode(matKhau), hoTen, email, sdt, vaiTro));
    }

    private Category_24133026 category(String ma, String ten, LoaiCategory_24133026 loai, String moTa) {
        return categoryRepository.save(new Category_24133026(ma, ten, loai, moTa));
    }

    private void nhiemVu(TaiKhoan_24133026 nguoi, Category_24133026 category, String ten, long soTien, String ngay,
                         TrangThaiDuyet_24133026 trangThai, String lyDo, String hinh, TaiKhoan_24133026 nguoiDuyet) {
        LocalDate ngayThucHien = LocalDate.parse(ngay);
        Project_24133026 p = new Project_24133026();
        p.setTenProject(ten);
        p.setMoTa(category.getLoai() == LoaiCategory_24133026.THU
                ? "Chuyển khoản vào tài khoản quỹ lớp. Minh chứng: biên lai chuyển tiền."
                : "Chi từ quỹ lớp. Minh chứng: hóa đơn mua hàng.");
        p.setSoTien(soTien);
        p.setNgayThucHien(ngayThucHien);
        p.setCategory(category);
        p.setNguoiKhaiBao(nguoi);
        p.setHinhMinhChung(hinh);
        p.setTrangThai(trangThai);
        p.setLyDoTuChoi(lyDo);
        p.setNgayKhaiBao(ngayThucHien.atTime(20, 0));
        if (nguoiDuyet != null) {
            p.setNguoiDuyet(nguoiDuyet);
            p.setNgayDuyet(ngayThucHien.plusDays(2).atTime(9, 0));
        }
        Project_24133026 daLuu = projectRepository.save(p);
        daLuu.setMaProject(String.format("NV%05d", daLuu.getId()));
        projectRepository.save(daLuu);
    }
}
