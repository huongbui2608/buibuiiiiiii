package vn.edu.quanlyquy.dto;

import vn.edu.quanlyquy.entity.Project_24133026;

import java.time.LocalDate;
import java.util.List;

/**
 * Số liệu cho trang Dashboard trong khoảng [tuNgay, denNgay] (null = không giới hạn).
 */
public record ThongKeDashboard_24133026(
        LocalDate tuNgay,
        LocalDate denNgay,
        long tongNhiemVu,
        long soChoDuyet,
        long soDaDuyet,
        long soTuChoi,
        long tongThuDaDuyet,
        long tongChiDaDuyet,
        long tongTienChoDuyet,
        List<ThongKeNhom_24133026> theoCategory,
        List<ThongKeNhom_24133026> theoThang,
        List<Project_24133026> dsNhiemVu) {

    /** Số dư = tổng thu đã duyệt - tổng chi đã duyệt. */
    public long getSoDu() {
        return tongThuDaDuyet - tongChiDaDuyet;
    }

    /** Tỉ lệ nhiệm vụ đã duyệt (%), làm tròn. */
    public long getTiLeDaDuyet() {
        return tongNhiemVu == 0 ? 0 : Math.round(soDaDuyet * 100.0 / tongNhiemVu);
    }
}
