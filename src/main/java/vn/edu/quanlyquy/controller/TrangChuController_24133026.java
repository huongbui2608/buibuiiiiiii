package vn.edu.quanlyquy.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import vn.edu.quanlyquy.service.ProjectService_24133026;

/**
 * Các trang công khai: Trang chủ và Sản phẩm (các nhiệm vụ đã được duyệt của quỹ).
 */
@Controller
public class TrangChuController_24133026 {

    private final ProjectService_24133026 projectService;

    public TrangChuController_24133026(ProjectService_24133026 projectService) {
        this.projectService = projectService;
    }

    @GetMapping("/")
    public String trangChu() {
        return "trang-chu";
    }

    @GetMapping("/san-pham")
    public String sanPham(@RequestParam(defaultValue = "") String tuKhoa,
                          @RequestParam(defaultValue = "1") int trang,
                          Model model) {
        model.addAttribute("trangDuLieu", projectService.timDaDuyet(tuKhoa, trang));
        model.addAttribute("tuKhoa", tuKhoa);
        return "san-pham";
    }
}
