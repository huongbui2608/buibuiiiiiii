package vn.edu.quanlyquy;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import vn.edu.quanlyquy.entity.NhiemVu_24133026;
import vn.edu.quanlyquy.repository.NhiemVuRepository_24133026;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1",
        "app.minhchung.thu-muc=target/test-minhchung"
})
class NhiemVuControllerTest_24133026 {

    private static final byte[] PNG_NHO = {
            (byte) 0x89, 'P', 'N', 'G', 0x0D, 0x0A, 0x1A, 0x0A, 0, 0, 0, 0
    };

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private NhiemVuRepository_24133026 nhiemVuRepository;

    private NhiemVu_24133026 timTheoTen(String ten) {
        return nhiemVuRepository.findAll().stream()
                .filter(nv -> nv.getTenNhiemVu().equals(ten))
                .findFirst().orElseThrow();
    }

    @Test
    void danhSachCoLienKetToiTrangChiTiet() throws Exception {
        NhiemVu_24133026 nv = timTheoTen("Đóng quỹ lớp tháng 1 năm 2026");
        mockMvc.perform(get("/nhiem-vu"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("/nhiem-vu/" + nv.getId())));
    }

    @Test
    void trangChiTietHienThiThongTinVaHinhMinhChung() throws Exception {
        NhiemVu_24133026 nv = timTheoTen("Đóng quỹ lớp tháng 1 năm 2026");
        mockMvc.perform(get("/nhiem-vu/" + nv.getId()))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Đóng quỹ lớp tháng 1 năm 2026")))
                .andExpect(content().string(containsString("500.000 VND")))
                .andExpect(content().string(containsString("Biên lai chuyển tiền")))
                .andExpect(content().string(containsString("src=\"/minhchung/bien-lai-quy-lop-thang-01-2026.png\"")));
    }

    @Test
    void nhiemVuKhongTonTaiTraVe404() throws Exception {
        mockMvc.perform(get("/nhiem-vu/999999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void taiLenMinhChungLuuVaoThuMucWeb() throws Exception {
        NhiemVu_24133026 nv = timTheoTen("Đóng quỹ lớp tháng 3 năm 2026");
        MockMultipartFile file = new MockMultipartFile("hinhMinhChung", "bien-lai.png", "image/png", PNG_NHO);

        mockMvc.perform(multipart("/nhiem-vu/" + nv.getId() + "/minh-chung")
                        .file(file)
                        .param("loaiMinhChung", "Biên lai chuyển tiền"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/nhiem-vu/" + nv.getId()))
                .andExpect(flash().attributeExists("thongBao"));

        NhiemVu_24133026 daLuu = nhiemVuRepository.findById(nv.getId()).orElseThrow();
        assertThat(daLuu.getHinhMinhChung()).startsWith("nhiemvu-" + nv.getId() + "-").endsWith(".png");
        Path fileDaLuu = Paths.get("target/test-minhchung", daLuu.getHinhMinhChung());
        assertThat(Files.exists(fileDaLuu)).isTrue();

        // Hình vừa lưu được phục vụ qua đường dẫn web /minhchung/...
        mockMvc.perform(get("/minhchung/" + daLuu.getHinhMinhChung()))
                .andExpect(status().isOk());
    }

    @Test
    void tuChoiFileKhongPhaiHinh() throws Exception {
        NhiemVu_24133026 nv = timTheoTen("Đóng quỹ lớp tháng 2 năm 2026");
        MockMultipartFile file = new MockMultipartFile("hinhMinhChung", "virus.png", "image/png",
                "khong phai hinh".getBytes());

        mockMvc.perform(multipart("/nhiem-vu/" + nv.getId() + "/minh-chung").file(file))
                .andExpect(status().is3xxRedirection())
                .andExpect(flash().attributeExists("loi"));

        assertThat(nhiemVuRepository.findById(nv.getId()).orElseThrow().getHinhMinhChung())
                .isEqualTo("bien-lai-quy-lop-thang-02-2026.png");
    }
}
