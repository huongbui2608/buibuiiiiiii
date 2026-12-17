# Website Quản lý quỹ lớp (Đề số 4)

- Môn: Lập trình Web – Đề thi quá trình HK1 2026-2027 – **Đề số 4**
- MSSV: **24133026**
- Công nghệ: Spring Boot 3.3.5, Spring Data JPA, Thymeleaf + Thymeleaf Layout Dialect, H2 Database, Java 17

## Chạy project

Cần JDK 17 trở lên. Chạy tại thư mục gốc của project:

```bash
# Windows
mvnw.cmd spring-boot:run
# Linux / macOS
./mvnw spring-boot:run
```

Mở http://localhost:8080

| Tài khoản | Mật khẩu | Vai trò |
|---|---|---|
| `admin` | `admin123` | Admin |
| `an`, `binh`, `chau` | `123456` | User |

- Dữ liệu mẫu (4 tài khoản, 6 category, 16 nhiệm vụ có hình minh chứng) tự nạp khi database còn trống.
- Database lưu ở `./data/` (xem bảng qua http://localhost:8080/h2-console, JDBC URL `jdbc:h2:file:./data/quanlyquy`, user `sa`). Xóa thư mục `data/` để nạp lại dữ liệu mẫu.
- Chạy test: `mvnw.cmd test` (17 test, mỗi câu có test riêng trong `DeThiTest_24133026`).
- Họ tên ở Footer cấu hình trong `src/main/resources/application.yml` (`app.sinh-vien.ho-ten`).

## Đối chiếu yêu cầu đề

| Câu | Yêu cầu | Thực hiện |
|---|---|---|
| 1 | Cấu trúc 03 tầng | `controller` (Presentation/MVC) → `service` + `service/impl` (Business) → `repository` (Data Access) + `entity`. Controller chỉ gọi Service, không gọi Repository |
| 1 | Database theo phân tích | 3 bảng `tai_khoan`, `category`, `project` (xem mục Thiết kế database) |
| 1 | Layout Dialect cho User và Admin | `templates/layouts/user-layout.html`, `templates/layouts/admin-layout.html`; các trang dùng `layout:decorate` |
| 1 | Header: Trang Chủ, Sản phẩm, Đăng nhập/profile, đăng xuất | `templates/fragments/header.html` (khách thấy *Đăng nhập*, đã đăng nhập thấy *Profile* và *Đăng xuất*; admin có thêm menu quản trị) |
| 1 | Footer: Họ tên, MSSV, Mã đề | `templates/fragments/footer.html`, dữ liệu từ `application.yml` qua `ThongTinChungAdvice_24133026` |
| 2 | Đăng ký, Đăng nhập, Đăng xuất dùng Session | `XacThucController_24133026`: lưu `TaiKhoanSession_24133026` vào `HttpSession`; đăng xuất `session.invalidate()`; `XacThucInterceptor_24133026` chặn trang cần đăng nhập. Mật khẩu mã hóa BCrypt |
| 2 | Đăng nhập thành công vào trang chủ User, sai thì quay lại đăng nhập | User → `/user/dashboard`, Admin → `/admin/dashboard`; sai thông tin → hiển thị lại trang đăng nhập kèm lỗi |
| 3 | Dashboard của user sau khi đăng nhập | `/user/dashboard`: thẻ số liệu (tổng nhiệm vụ, chờ duyệt, đã duyệt, từ chối, tổng thu, tổng chi, chênh lệch), thống kê theo Category và theo tháng, danh sách nhiệm vụ |
| 3 | Lọc theo ngày bắt đầu và ngày kết thúc | Bộ lọc `tuNgay`, `denNgay` (theo ngày thực hiện), kiểm tra ngày bắt đầu ≤ ngày kết thúc |
| 4 | Trang chi tiết 01 nhiệm vụ có hình minh chứng lưu trong thư mục web | `/user/nhiem-vu/{id}` (và `/admin/projects/{id}`): ví dụ "Đóng quỹ lớp tháng 1 năm 2026" với biên lai chuyển tiền. Hình lưu trong `uploads/minhchung/`, truy cập qua `/minhchung/<tên-file>` (`WebConfig_24133026`) |
| 5 | Admin duyệt nhiệm vụ user đã khai báo (xem, duyệt, từ chối có lý do) | `/admin/projects/{id}`: nút Duyệt; Từ chối bắt buộc nhập lý do, user thấy lý do ở trang của mình |
| 5 | CRUD bảng Project và Category | `AdminProjectController_24133026` (`/admin/projects`), `AdminCategoryController_24133026` (`/admin/categories`): xem, thêm, sửa, xóa |
| 5 | Tìm theo tên hoặc mã, phân trang 10 nhiệm vụ/trang | Ô tìm kiếm theo mã hoặc tên (không phân biệt hoa thường), lọc trạng thái; `PageRequest` 10 dòng/trang |

## Thiết kế database

```
tai_khoan                    category                       project (nhiệm vụ)
---------                    --------                       ------------------
id (PK)                      id (PK)                        id (PK)
ten_dang_nhap (unique)       ma_category (unique)           ma_project (unique, NV00001)
mat_khau (BCrypt)            ten_category                   ten_project
ho_ten                       loai (THU | CHI)               mo_ta
email (unique)               mo_ta                          so_tien
so_dien_thoai                                               ngay_thuc_hien
vai_tro (USER | ADMIN)                                      category_id        → category.id
ngay_tao                                                    nguoi_khai_bao_id  → tai_khoan.id
                                                            hinh_minh_chung (tên file)
                                                            trang_thai (CHO_DUYET | DA_DUYET | TU_CHOI)
                                                            ly_do_tu_choi
                                                            ngay_khai_bao, ngay_duyet
                                                            nguoi_duyet_id     → tai_khoan.id
```

Phân tích: mỗi thành viên (USER) khai báo các nhiệm vụ của quỹ lớp: khoản đóng quỹ (Category loại THU) hoặc khoản chi cho lớp (Category loại CHI), kèm hình minh chứng (biên lai chuyển tiền, hóa đơn). Admin duyệt hoặc từ chối có lý do. Chỉ nhiệm vụ đã duyệt mới được tính vào tổng thu/chi và hiển thị công khai ở trang "Sản phẩm".

## Cấu trúc

Mọi Class, Interface, Controller, Service đặt tên theo quy tắc `TênClass_MSSV.java`.

```
src/main/java/vn/edu/quanlyquy/
├── QuanLyQuyApplication_24133026.java
├── controller/                         ← Presentation layer (MVC)
│   ├── TrangChuController_24133026.java        (Trang chủ, Sản phẩm)
│   ├── XacThucController_24133026.java         (Câu 2)
│   ├── ProfileController_24133026.java
│   ├── user/UserDashboardController_24133026.java   (Câu 3)
│   ├── user/UserNhiemVuController_24133026.java     (Câu 4, khai báo nhiệm vụ)
│   ├── admin/AdminDashboardController_24133026.java
│   ├── admin/AdminProjectController_24133026.java   (Câu 5)
│   └── admin/AdminCategoryController_24133026.java  (Câu 5)
├── service/                            ← Business layer (interface)
│   ├── TaiKhoanService_24133026.java, CategoryService_24133026.java, ProjectService_24133026.java
│   ├── DashboardService_24133026.java, LuuTruMinhChungService_24133026.java
│   └── impl/  (…ServiceImpl_24133026.java)
├── repository/                         ← Data Access layer
│   ├── TaiKhoanRepository_24133026.java, CategoryRepository_24133026.java, ProjectRepository_24133026.java
├── entity/   TaiKhoan_, Category_, Project_, VaiTro_, LoaiCategory_, TrangThaiDuyet_ (…_24133026.java)
├── dto/      form đăng ký/đăng nhập/profile/nhiệm vụ, thông tin session, số liệu thống kê
├── config/   WebConfig_, XacThucInterceptor_, ThongTinChungAdvice_, MatKhauConfig_, KhoiTaoDuLieu_
└── exception/

src/main/resources/templates/
├── layouts/   user-layout.html, admin-layout.html      (Layout Dialect)
├── fragments/ header, footer, thong-bao, phan-trang, thong-ke, nhiem-vu
├── auth/      dang-nhap, dang-ky
├── user/      dashboard, nhiem-vu-form, nhiem-vu-chi-tiet
├── admin/     dashboard, project-list/-chi-tiet/-form, category-list/-chi-tiet/-form
└── trang-chu, san-pham, profile, error/

uploads/minhchung/   ← thư mục web chứa hình minh chứng (/minhchung/…)
```
