package vn.edu.quanlyquy;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.quanlyquy.dto.TaiKhoanSession_24133026;
import vn.edu.quanlyquy.entity.Project_24133026;
import vn.edu.quanlyquy.entity.TrangThaiDuyet_24133026;
import vn.edu.quanlyquy.repository.CategoryRepository_24133026;
import vn.edu.quanlyquy.repository.ProjectRepository_24133026;
import vn.edu.quanlyquy.repository.TaiKhoanRepository_24133026;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Kiểm thử theo từng câu của đề (dữ liệu mẫu được nạp bởi KhoiTaoDuLieu_24133026).
 * Mỗi test chạy trong transaction và được rollback sau khi chạy.
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1",
        "app.minhchung.thu-muc=target/test-minhchung",
        "app.sinh-vien.ho-ten=Sinh Vien Test"
})
class DeThiTest_24133026 {

    private static final byte[] PNG = {(byte) 0x89, 'P', 'N', 'G', 0x0D, 0x0A, 0x1A, 0x0A, 0, 0, 0, 0};

    @Autowired private MockMvc mvc;
    @Autowired private ProjectRepository_24133026 projectRepository;
    @Autowired private CategoryRepository_24133026 categoryRepository;
    @Autowired private TaiKhoanRepository_24133026 taiKhoanRepository;

    private MockHttpSession dangNhap(String ten, String matKhau) throws Exception {
        MvcResult r = mvc.perform(post("/dang-nhap").param("tenDangNhap", ten).param("matKhau", matKhau))
                .andExpect(status().is3xxRedirection()).andReturn();
        return (MockHttpSession) r.getRequest().getSession(false);
    }

    private Project_24133026 nhiemVuCua(String tenDangNhap, String tenNhiemVu) {
        return projectRepository.findAll().stream()
                .filter(p -> p.getNguoiKhaiBao().getTenDangNhap().equals(tenDangNhap) && p.getTenProject().equals(tenNhiemVu))
                .findFirst().orElseThrow();
    }

    private static int demDong(String html) {
        Matcher m = Pattern.compile("NV\\d{5}</td>").matcher(html);
        int n = 0;
        while (m.find()) n++;
        return n;
    }

    // ================= Câu 1: Layout Dialect, Header, Footer =================

    @Test
    void cau1_layoutUserCoHeaderVaFooter() throws Exception {
        mvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(allOf(
                        containsString(">Trang Chủ<"), containsString(">Sản phẩm<"), containsString(">Đăng nhập<"),
                        containsString("Họ tên: <strong>Sinh Vien Test</strong>"),
                        containsString("MSSV: <strong>24133026</strong>"),
                        containsString("Mã đề: <strong>Đề số 4</strong>"),
                        containsString("class=\"vai-tro-user\""))));

        MockHttpSession s = dangNhap("an", "123456");
        mvc.perform(get("/user/dashboard").session(s))
                .andExpect(content().string(allOf(containsString("Profile (Nguyễn Văn An)"),
                        containsString(">Đăng xuất<"), not(containsString(">Đăng nhập<")))));
    }

    @Test
    void cau1_layoutAdminRieng() throws Exception {
        MockHttpSession s = dangNhap("admin", "admin123");
        mvc.perform(get("/admin/dashboard").session(s))
                .andExpect(status().isOk())
                .andExpect(content().string(allOf(
                        containsString("class=\"vai-tro-admin\""), containsString(">Trang Chủ<"),
                        containsString(">Sản phẩm<"), containsString("Profile (Quản trị viên quỹ lớp)"),
                        containsString(">Đăng xuất<"), containsString("Mã đề: <strong>Đề số 4</strong>"))));
    }

    // ================= Câu 2: Đăng ký, Đăng nhập, Đăng xuất (Session) =================

    @Test
    void cau2_dangKyRoiDangNhapVaoTrangChuUser() throws Exception {
        mvc.perform(post("/dang-ky").param("hoTen", "Phạm Thu Dung").param("tenDangNhap", "dung")
                        .param("email", "dung@example.com").param("soDienThoai", "0944444444")
                        .param("matKhau", "matkhau1").param("nhapLaiMatKhau", "matkhau1"))
                .andExpect(redirectedUrl("/dang-nhap"));
        assertThat(taiKhoanRepository.findByTenDangNhap("dung")).isPresent();
        assertThat(taiKhoanRepository.findByTenDangNhap("dung").get().getMatKhau()).isNotEqualTo("matkhau1");

        MvcResult r = mvc.perform(post("/dang-nhap").param("tenDangNhap", "dung").param("matKhau", "matkhau1"))
                .andExpect(redirectedUrl("/user/dashboard")).andReturn();
        Object tk = r.getRequest().getSession(false).getAttribute(TaiKhoanSession_24133026.KHOA_SESSION);
        assertThat(tk).isInstanceOf(TaiKhoanSession_24133026.class);
    }

    @Test
    void cau2_dangKyTrungTenHoacMatKhauKhongKhop() throws Exception {
        mvc.perform(post("/dang-ky").param("hoTen", "A").param("tenDangNhap", "an").param("email", "moi@example.com")
                        .param("matKhau", "123456").param("nhapLaiMatKhau", "123456"))
                .andExpect(status().isOk()).andExpect(content().string(containsString("Tên đăng nhập đã tồn tại")));
        mvc.perform(post("/dang-ky").param("hoTen", "A").param("tenDangNhap", "moimoi").param("email", "moi@example.com")
                        .param("matKhau", "123456").param("nhapLaiMatKhau", "654321"))
                .andExpect(status().isOk()).andExpect(content().string(containsString("Mật khẩu nhập lại không khớp")));
    }

    @Test
    void cau2_dangNhapSaiQuayLaiTrangDangNhap() throws Exception {
        mvc.perform(post("/dang-nhap").param("tenDangNhap", "an").param("matKhau", "sai-mat-khau"))
                .andExpect(status().isOk())
                .andExpect(content().string(allOf(containsString("<h1>Đăng nhập</h1>"),
                        containsString("Tên đăng nhập hoặc mật khẩu không đúng."))));
    }

    @Test
    void cau2_dangXuatHuySessionVaChanTrangCanDangNhap() throws Exception {
        mvc.perform(get("/user/dashboard")).andExpect(redirectedUrl("/dang-nhap?yeuCau"));

        MockHttpSession s = dangNhap("an", "123456");
        mvc.perform(get("/user/dashboard").session(s)).andExpect(status().isOk());
        mvc.perform(post("/dang-xuat").session(s)).andExpect(redirectedUrl("/dang-nhap"));
        assertThat(s.isInvalid()).isTrue();
    }

    @Test
    void cau2_adminDangNhapVaoTrangAdmin_userKhongVaoDuocAdmin() throws Exception {
        mvc.perform(post("/dang-nhap").param("tenDangNhap", "admin").param("matKhau", "admin123"))
                .andExpect(redirectedUrl("/admin/dashboard"));
        MockHttpSession user = dangNhap("an", "123456");
        mvc.perform(get("/admin/projects").session(user)).andExpect(status().isForbidden());
    }

    // ================= Câu 3: Dashboard + thống kê + lọc theo ngày =================

    @Test
    void cau3_dashboardThongKeVaLocTheoNgay() throws Exception {
        MockHttpSession s = dangNhap("an", "123456");
        // An: 6 nhiệm vụ, 3 đã duyệt (150.000 đ), 2 chờ duyệt, 1 từ chối
        String html = mvc.perform(get("/user/dashboard").session(s))
                .andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
        assertThat(demDong(html)).isEqualTo(6);
        assertThat(html).contains("150.000 đ").contains("Thống kê theo Category").contains("Thống kê theo tháng");

        // Lọc tháng 1/2026: chỉ còn 1 nhiệm vụ
        String loc = mvc.perform(get("/user/dashboard").session(s)
                        .param("tuNgay", "2026-01-01").param("denNgay", "2026-01-31"))
                .andReturn().getResponse().getContentAsString();
        assertThat(demDong(loc)).isEqualTo(1);
        assertThat(loc).contains("Đóng quỹ lớp tháng 1 năm 2026").doesNotContain("Đóng quỹ lớp tháng 2 năm 2026");

        // Ngày bắt đầu sau ngày kết thúc: báo lỗi
        mvc.perform(get("/user/dashboard").session(s).param("tuNgay", "2026-05-01").param("denNgay", "2026-01-01"))
                .andExpect(content().string(containsString("Ngày bắt đầu phải trước hoặc bằng ngày kết thúc.")));
    }

    // ================= Câu 4: Trang chi tiết nhiệm vụ + hình minh chứng =================

    @Test
    void cau4_chiTietNhiemVuCoHinhMinhChung() throws Exception {
        MockHttpSession s = dangNhap("an", "123456");
        Project_24133026 p = nhiemVuCua("an", "Đóng quỹ lớp tháng 1 năm 2026");
        mvc.perform(get("/user/nhiem-vu/" + p.getId()).session(s))
                .andExpect(status().isOk())
                .andExpect(content().string(allOf(
                        containsString("Đóng quỹ lớp tháng 1 năm 2026"), containsString("50.000 VND"),
                        containsString(p.getMaProject()),
                        containsString("src=\"/minhchung/bl-an-2026-01.png\""))));
    }

    @Test
    void cau4_khongXemDuocNhiemVuCuaNguoiKhac() throws Exception {
        MockHttpSession s = dangNhap("an", "123456");
        Project_24133026 cuaBinh = nhiemVuCua("binh", "Chi mua giấy, bút cho lớp");
        mvc.perform(get("/user/nhiem-vu/" + cuaBinh.getId()).session(s)).andExpect(status().isNotFound());
    }

    @Test
    void cau4_khaiBaoLuuHinhVaoThuMucWeb() throws Exception {
        MockHttpSession s = dangNhap("an", "123456");
        Long catId = categoryRepository.findAll().stream()
                .filter(c -> c.getMaCategory().equals("QL-THANG")).findFirst().orElseThrow().getId();

        MvcResult r = mvc.perform(multipart("/user/nhiem-vu/moi").file(new MockMultipartFile("hinhMinhChung", "bl.png", "image/png", PNG))
                        .session(s).param("tenProject", "Đóng quỹ lớp tháng 6 năm 2026").param("soTien", "50000")
                        .param("ngayThucHien", "2026-06-05").param("categoryId", catId.toString()))
                .andExpect(status().is3xxRedirection()).andReturn();
        Project_24133026 moi = nhiemVuCua("an", "Đóng quỹ lớp tháng 6 năm 2026");
        assertThat(r.getResponse().getRedirectedUrl()).isEqualTo("/user/nhiem-vu/" + moi.getId());
        assertThat(moi.getTrangThai()).isEqualTo(TrangThaiDuyet_24133026.CHO_DUYET);
        assertThat(moi.getMaProject()).matches("NV\\d{5}");
        assertThat(Files.exists(Paths.get("target/test-minhchung", moi.getHinhMinhChung()))).isTrue();
        mvc.perform(get("/minhchung/" + moi.getHinhMinhChung())).andExpect(status().isOk());

        // File không phải hình bị từ chối
        mvc.perform(multipart("/user/nhiem-vu/moi").file(new MockMultipartFile("hinhMinhChung", "x.png", "image/png", "abc".getBytes()))
                        .session(s).param("tenProject", "Thử").param("soTien", "50000")
                        .param("ngayThucHien", "2026-06-05").param("categoryId", catId.toString()))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Nội dung file không phải là hình ảnh.")));
    }

    // ================= Câu 5: Admin duyệt, CRUD Project & Category, tìm kiếm, phân trang =================

    @Test
    void cau5_phanTrang10NhiemVuMotTrang() throws Exception {
        MockHttpSession s = dangNhap("admin", "admin123");
        String trang1 = mvc.perform(get("/admin/projects").session(s)).andReturn().getResponse().getContentAsString();
        String trang2 = mvc.perform(get("/admin/projects").session(s).param("trang", "2")).andReturn().getResponse().getContentAsString();
        assertThat(demDong(trang1)).isEqualTo(10);
        assertThat(demDong(trang2)).isEqualTo(6);
        assertThat(trang1).contains("Trang 1/2 - 16 kết quả");
    }

    @Test
    void cau5_timTheoMaHoacTen() throws Exception {
        MockHttpSession s = dangNhap("admin", "admin123");
        String theoMa = mvc.perform(get("/admin/projects").session(s).param("tuKhoa", "nv00001"))
                .andReturn().getResponse().getContentAsString();
        assertThat(demDong(theoMa)).isEqualTo(1);
        assertThat(theoMa).contains("NV00001</td>");

        String theoTen = mvc.perform(get("/admin/projects").session(s).param("tuKhoa", "dã ngoại"))
                .andReturn().getResponse().getContentAsString();
        assertThat(demDong(theoTen)).isEqualTo(2);

        String choDuyet = mvc.perform(get("/admin/projects").session(s).param("trangThai", "CHO_DUYET"))
                .andReturn().getResponse().getContentAsString();
        assertThat(demDong(choDuyet)).isEqualTo(6);

        String cat = mvc.perform(get("/admin/categories").session(s).param("tuKhoa", "chi-"))
                .andReturn().getResponse().getContentAsString();
        assertThat(cat).contains("CHI-HOATDONG").contains("CHI-VPP").contains("CHI-KHENTHUONG").doesNotContain("QL-THANG</td>");
    }

    @Test
    void cau5_duyetVaTuChoiCoLyDo() throws Exception {
        MockHttpSession s = dangNhap("admin", "admin123");
        Project_24133026 p = nhiemVuCua("an", "Đóng quỹ lớp tháng 5 năm 2026");

        mvc.perform(get("/admin/projects/" + p.getId()).session(s))
                .andExpect(content().string(allOf(containsString("src=\"/minhchung/bl-an-2026-05.png\""),
                        containsString("Lý do từ chối (bắt buộc)"))));

        // Từ chối không có lý do: báo lỗi, trạng thái giữ nguyên
        mvc.perform(post("/admin/projects/" + p.getId() + "/tu-choi").session(s).param("lyDo", "  "))
                .andExpect(flash().attribute("loi", "Vui lòng nhập lý do từ chối"));
        assertThat(projectRepository.findById(p.getId()).orElseThrow().getTrangThai()).isEqualTo(TrangThaiDuyet_24133026.CHO_DUYET);

        // Từ chối có lý do
        mvc.perform(post("/admin/projects/" + p.getId() + "/tu-choi").session(s).param("lyDo", "Biên lai bị mờ"))
                .andExpect(redirectedUrl("/admin/projects/" + p.getId()));
        Project_24133026 tuChoi = projectRepository.findById(p.getId()).orElseThrow();
        assertThat(tuChoi.getTrangThai()).isEqualTo(TrangThaiDuyet_24133026.TU_CHOI);
        assertThat(tuChoi.getLyDoTuChoi()).isEqualTo("Biên lai bị mờ");

        // User thấy lý do từ chối trên trang chi tiết
        MockHttpSession an = dangNhap("an", "123456");
        mvc.perform(get("/user/nhiem-vu/" + p.getId()).session(an)).andExpect(content().string(containsString("Biên lai bị mờ")));

        // Duyệt
        mvc.perform(post("/admin/projects/" + p.getId() + "/duyet").session(s));
        Project_24133026 daDuyet = projectRepository.findById(p.getId()).orElseThrow();
        assertThat(daDuyet.getTrangThai()).isEqualTo(TrangThaiDuyet_24133026.DA_DUYET);
        assertThat(daDuyet.getNguoiDuyet().getTenDangNhap()).isEqualTo("admin");
        assertThat(daDuyet.getLyDoTuChoi()).isNull();
    }

    @Test
    void cau5_crudProject() throws Exception {
        MockHttpSession s = dangNhap("admin", "admin123");
        Long catId = categoryRepository.findAll().get(0).getId();
        Long anId = taiKhoanRepository.findByTenDangNhap("an").orElseThrow().getId();

        mvc.perform(multipart("/admin/projects/moi").file(new MockMultipartFile("hinhMinhChung", "a.png", "image/png", PNG))
                        .session(s).param("tenProject", "Nhiệm vụ admin tạo").param("soTien", "70000")
                        .param("ngayThucHien", "2026-07-01").param("categoryId", catId.toString())
                        .param("nguoiKhaiBaoId", anId.toString()))
                .andExpect(status().is3xxRedirection());
        Project_24133026 p = nhiemVuCua("an", "Nhiệm vụ admin tạo");
        assertThat(p.getTrangThai()).isEqualTo(TrangThaiDuyet_24133026.DA_DUYET);

        mvc.perform(multipart("/admin/projects/" + p.getId() + "/sua").session(s)
                        .param("tenProject", "Nhiệm vụ admin đã sửa").param("soTien", "80000")
                        .param("ngayThucHien", "2026-07-02").param("categoryId", catId.toString())
                        .param("nguoiKhaiBaoId", anId.toString()))
                .andExpect(redirectedUrl("/admin/projects/" + p.getId()));
        assertThat(projectRepository.findById(p.getId()).orElseThrow().getSoTien()).isEqualTo(80000L);

        mvc.perform(post("/admin/projects/" + p.getId() + "/xoa").session(s)).andExpect(redirectedUrl("/admin/projects"));
        assertThat(projectRepository.findById(p.getId())).isEmpty();
    }

    @Test
    void cau5_crudCategory() throws Exception {
        MockHttpSession s = dangNhap("admin", "admin123");

        mvc.perform(post("/admin/categories/moi").session(s).param("maCategory", "chi-in")
                        .param("tenCategory", "Chi in ấn").param("loai", "CHI").param("moTa", "In tài liệu"))
                .andExpect(redirectedUrl("/admin/categories"));
        var c = categoryRepository.findAll().stream().filter(x -> x.getMaCategory().equals("CHI-IN")).findFirst().orElseThrow();

        // Trùng mã
        mvc.perform(post("/admin/categories/moi").session(s).param("maCategory", "CHI-IN")
                        .param("tenCategory", "Khác").param("loai", "CHI"))
                .andExpect(status().isOk()).andExpect(content().string(containsString("Mã category đã tồn tại")));

        mvc.perform(get("/admin/categories/" + c.getId()).session(s)).andExpect(content().string(containsString("Chi in ấn")));

        mvc.perform(post("/admin/categories/" + c.getId() + "/sua").session(s).param("maCategory", "CHI-IN")
                        .param("tenCategory", "Chi in ấn tài liệu").param("loai", "CHI"))
                .andExpect(redirectedUrl("/admin/categories"));
        assertThat(categoryRepository.findById(c.getId()).orElseThrow().getTenCategory()).isEqualTo("Chi in ấn tài liệu");

        mvc.perform(post("/admin/categories/" + c.getId() + "/xoa").session(s)).andExpect(redirectedUrl("/admin/categories"));
        assertThat(categoryRepository.findById(c.getId())).isEmpty();

        // Không xóa được category đang có nhiệm vụ
        var dangDung = categoryRepository.findAll().stream().filter(x -> x.getMaCategory().equals("QL-THANG")).findFirst().orElseThrow();
        mvc.perform(post("/admin/categories/" + dangDung.getId() + "/xoa").session(s))
                .andExpect(flash().attributeExists("loi"));
        assertThat(categoryRepository.findById(dangDung.getId())).isPresent();
    }

    // ================= Trang Sản phẩm + Profile =================

    @Test
    void sanPhamChiHienNhiemVuDaDuyet_profileCapNhatDuoc() throws Exception {
        String html = mvc.perform(get("/san-pham")).andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
        assertThat(demDong(html)).isEqualTo(8); // 8 nhiệm vụ đã duyệt trong dữ liệu mẫu

        MockHttpSession s = dangNhap("chau", "123456");
        mvc.perform(post("/profile").session(s).param("hoTen", "Lê Minh Châu B").param("email", "chau@quylop.example.com")
                        .param("soDienThoai", "").param("matKhauHienTai", "").param("matKhauMoi", ""))
                .andExpect(redirectedUrl("/profile"));
        mvc.perform(get("/profile").session(s)).andExpect(content().string(containsString("Profile (Lê Minh Châu B)")));
    }
}
