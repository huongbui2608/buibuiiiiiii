package vn.edu.quanlyquy.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import vn.edu.quanlyquy.entity.NhiemVu_24133026;
import vn.edu.quanlyquy.entity.TrangThaiNhiemVu_24133026;
import vn.edu.quanlyquy.repository.NhiemVuRepository_24133026;

import java.time.LocalDate;
import java.util.List;

/**
 * Nạp dữ liệu mẫu khi database còn trống.
 * Hình minh chứng mẫu nằm sẵn trong thư mục web uploads/minhchung.
 */
@Component
public class KhoiTaoDuLieu_24133026 implements CommandLineRunner {

    private final NhiemVuRepository_24133026 nhiemVuRepository;

    public KhoiTaoDuLieu_24133026(NhiemVuRepository_24133026 nhiemVuRepository) {
        this.nhiemVuRepository = nhiemVuRepository;
    }

    @Override
    public void run(String... args) {
        if (nhiemVuRepository.count() > 0) {
            return;
        }
        nhiemVuRepository.saveAll(List.of(
                new NhiemVu_24133026(
                        "Đóng quỹ lớp tháng 1 năm 2026",
                        "Chuyển khoản quỹ lớp tháng 1/2026. Nội dung chuyển khoản: \"24133026 dong quy lop thang 01/2026\".",
                        LocalDate.of(2026, 1, 10), LocalDate.of(2026, 1, 5),
                        500_000L, TrangThaiNhiemVu_24133026.HOAN_THANH,
                        "Biên lai chuyển tiền", "bien-lai-quy-lop-thang-01-2026.png"),
                new NhiemVu_24133026(
                        "Đóng quỹ lớp tháng 2 năm 2026",
                        "Chuyển khoản quỹ lớp tháng 2/2026. Nội dung chuyển khoản: \"24133026 dong quy lop thang 02/2026\".",
                        LocalDate.of(2026, 2, 10), LocalDate.of(2026, 2, 6),
                        500_000L, TrangThaiNhiemVu_24133026.HOAN_THANH,
                        "Biên lai chuyển tiền", "bien-lai-quy-lop-thang-02-2026.png"),
                new NhiemVu_24133026(
                        "Đóng quỹ lớp tháng 3 năm 2026",
                        "Chuyển khoản quỹ lớp tháng 3/2026. Chưa có minh chứng: tải biên lai lên tại trang chi tiết.",
                        LocalDate.of(2026, 3, 10), null,
                        500_000L, TrangThaiNhiemVu_24133026.CHUA_THUC_HIEN,
                        null, null)
        ));
    }
}
