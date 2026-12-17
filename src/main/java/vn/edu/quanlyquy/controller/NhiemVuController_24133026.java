package vn.edu.quanlyquy.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import vn.edu.quanlyquy.exception.MinhChungKhongHopLeException_24133026;
import vn.edu.quanlyquy.service.NhiemVuService_24133026;

@Controller
public class NhiemVuController_24133026 {

    private final NhiemVuService_24133026 nhiemVuService;

    public NhiemVuController_24133026(NhiemVuService_24133026 nhiemVuService) {
        this.nhiemVuService = nhiemVuService;
    }

    @GetMapping("/")
    public String trangChu() {
        return "redirect:/nhiem-vu";
    }

    /** Danh sách nhiệm vụ, mỗi dòng có liên kết tới trang chi tiết. */
    @GetMapping("/nhiem-vu")
    public String danhSach(Model model) {
        model.addAttribute("dsNhiemVu", nhiemVuService.layTatCa());
        return "nhiemvu/danh-sach";
    }

    /** Trang chi tiết 01 nhiệm vụ, kèm hình minh chứng lấy từ thư mục web /minhchung. */
    @GetMapping("/nhiem-vu/{id}")
    public String chiTiet(@PathVariable Long id, Model model) {
        model.addAttribute("nhiemVu", nhiemVuService.layTheoId(id));
        return "nhiemvu/chi-tiet";
    }

    /** Tải lên (hoặc thay) hình minh chứng cho nhiệm vụ. */
    @PostMapping("/nhiem-vu/{id}/minh-chung")
    public String taiLenMinhChung(@PathVariable Long id,
                                  @RequestParam("hinhMinhChung") MultipartFile hinhMinhChung,
                                  @RequestParam(value = "loaiMinhChung", required = false) String loaiMinhChung,
                                  RedirectAttributes redirectAttributes) {
        try {
            nhiemVuService.capNhatMinhChung(id, hinhMinhChung, loaiMinhChung);
            redirectAttributes.addFlashAttribute("thongBao", "Đã lưu hình minh chứng.");
        } catch (MinhChungKhongHopLeException_24133026 e) {
            redirectAttributes.addFlashAttribute("loi", e.getMessage());
        }
        return "redirect:/nhiem-vu/" + id;
    }
}
