package vn.edu.quanlyquy.controller.admin;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import vn.edu.quanlyquy.exception.NghiepVuException_24133026;
import vn.edu.quanlyquy.service.DashboardService_24133026;
import vn.edu.quanlyquy.service.ProjectService_24133026;
import vn.edu.quanlyquy.service.TaiKhoanService_24133026;

import java.time.LocalDate;

/**
 * Trang chủ Admin: thống kê toàn quỹ, lọc theo ngày.
 */
@Controller
public class AdminDashboardController_24133026 {

    private final DashboardService_24133026 dashboardService;
    private final TaiKhoanService_24133026 taiKhoanService;
    private final ProjectService_24133026 projectService;

    public AdminDashboardController_24133026(DashboardService_24133026 dashboardService,
                                             TaiKhoanService_24133026 taiKhoanService,
                                             ProjectService_24133026 projectService) {
        this.dashboardService = dashboardService;
        this.taiKhoanService = taiKhoanService;
        this.projectService = projectService;
    }

    @GetMapping("/admin/dashboard")
    public String dashboard(@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate tuNgay,
                            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate denNgay,
                            Model model) {
        try {
            model.addAttribute("thongKe", dashboardService.thongKeToanQuy(tuNgay, denNgay));
        } catch (NghiepVuException_24133026 e) {
            model.addAttribute("loi", e.getMessage());
            model.addAttribute("thongKe", dashboardService.thongKeToanQuy(null, null));
        }
        model.addAttribute("tuNgay", tuNgay);
        model.addAttribute("denNgay", denNgay);
        model.addAttribute("soThanhVien", taiKhoanService.layDanhSachThanhVien().size());
        model.addAttribute("soChoDuyetToanBo", projectService.demChoDuyet());
        return "admin/dashboard";
    }
}
