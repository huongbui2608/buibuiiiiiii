package vn.edu.quanlyquy.controller.user;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;
import vn.edu.quanlyquy.dto.TaiKhoanSession_24133026;
import vn.edu.quanlyquy.exception.NghiepVuException_24133026;
import vn.edu.quanlyquy.service.DashboardService_24133026;

import java.time.LocalDate;

/**
 * Câu 3: Dashboard (trang chủ) của User sau khi đăng nhập: thông tin và thống kê
 * các nhiệm vụ đã khai báo, lọc theo ngày bắt đầu và ngày kết thúc.
 */
@Controller
public class UserDashboardController_24133026 {

    private final DashboardService_24133026 dashboardService;

    public UserDashboardController_24133026(DashboardService_24133026 dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/user/dashboard")
    public String dashboard(@SessionAttribute(TaiKhoanSession_24133026.KHOA_SESSION) TaiKhoanSession_24133026 nguoiDung,
                            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate tuNgay,
                            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate denNgay,
                            Model model) {
        try {
            model.addAttribute("thongKe", dashboardService.thongKeUser(nguoiDung.getId(), tuNgay, denNgay));
        } catch (NghiepVuException_24133026 e) {
            model.addAttribute("loi", e.getMessage());
            model.addAttribute("thongKe", dashboardService.thongKeUser(nguoiDung.getId(), null, null));
        }
        model.addAttribute("tuNgay", tuNgay);
        model.addAttribute("denNgay", denNgay);
        return "user/dashboard";
    }
}
