package vn.edu.quanlyquy.service;

import vn.edu.quanlyquy.dto.ThongKeDashboard_24133026;

import java.time.LocalDate;

public interface DashboardService_24133026 {

    /** Thống kê nhiệm vụ của một user, lọc theo ngày thực hiện trong [tuNgay, denNgay]. */
    ThongKeDashboard_24133026 thongKeUser(Long userId, LocalDate tuNgay, LocalDate denNgay);

    /** Thống kê toàn quỹ (dashboard admin), lọc theo ngày thực hiện. */
    ThongKeDashboard_24133026 thongKeToanQuy(LocalDate tuNgay, LocalDate denNgay);
}
