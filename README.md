# Website Quản lý quỹ lớp – Câu 4: Trang chi tiết nhiệm vụ

- MSSV: **24133026**
- Công nghệ: Spring Boot 3.3.5 + Spring Data JPA + Thymeleaf, database H2 (Java 17)

## Yêu cầu Câu 4

> Xây dựng trang chi tiết 01 nhiệm vụ nào đó, thông tin nhiệm vụ có hình minh chứng của nhiệm vụ được lưu vào thư mục trên web.
> Ví dụ: công việc là đóng phí tháng 1 năm 2026 thì hình minh chứng là biên lai chuyển tiền.

Cách đáp ứng:

| Yêu cầu | Thực hiện |
|---|---|
| Trang chi tiết 01 nhiệm vụ | `GET /nhiem-vu/{id}` → `templates/nhiemvu/chi-tiet.html`: tên, mô tả, số tiền, hạn, ngày hoàn thành, trạng thái, loại minh chứng, file minh chứng |
| Có hình minh chứng | Hình hiển thị ngay trên trang chi tiết; bấm vào hình để xem kích thước đầy đủ |
| Hình lưu vào thư mục trên web | File hình nằm trong thư mục `uploads/minhchung/`, được công khai trên web ở đường dẫn `/minhchung/<tên-file>` (cấu hình trong `WebConfig_24133026`). Database chỉ lưu tên file (cột `hinh_minh_chung`) |
| Ví dụ đóng phí tháng 1/2026 → biên lai | Dữ liệu mẫu: nhiệm vụ **"Đóng quỹ lớp tháng 1 năm 2026"**, minh chứng `bien-lai-quy-lop-thang-01-2026.png` (biên lai chuyển tiền) |

Ngoài ra trang chi tiết có form **tải lên/thay hình minh chứng**: file được kiểm tra (đuôi .png/.jpg/.jpeg/.gif/.webp, nội dung đúng là hình, tối đa 5MB), đặt tên mới phía server rồi lưu vào thư mục `uploads/minhchung/`.

## Quy tắc đặt tên

Mọi Class, Interface, Controller, Service đặt theo quy tắc `TênClass_MSSV.java`:

```
src/main/java/vn/edu/quanlyquy/
├── QuanLyQuyApplication_24133026.java
├── config/
│   ├── KhoiTaoDuLieu_24133026.java            (nạp dữ liệu mẫu)
│   └── WebConfig_24133026.java                (công khai thư mục /minhchung)
├── controller/
│   └── NhiemVuController_24133026.java        (Presentation layer)
├── service/
│   ├── NhiemVuService_24133026.java           (interface, Business layer)
│   ├── LuuTruMinhChungService_24133026.java   (interface)
│   └── impl/
│       ├── NhiemVuServiceImpl_24133026.java
│       └── LuuTruMinhChungServiceImpl_24133026.java
├── repository/
│   └── NhiemVuRepository_24133026.java        (interface, Data Access layer)
├── entity/
│   ├── NhiemVu_24133026.java
│   └── TrangThaiNhiemVu_24133026.java
└── exception/
    ├── KhongTimThayNhiemVuException_24133026.java
    └── MinhChungKhongHopLeException_24133026.java

src/main/resources/templates/nhiemvu/
├── danh-sach.html
└── chi-tiet.html

uploads/minhchung/                              (thư mục hình minh chứng trên web)
├── bien-lai-quy-lop-thang-01-2026.png
└── bien-lai-quy-lop-thang-02-2026.png
```

## Chạy project

Cần JDK 17 trở lên. Chạy tại thư mục gốc của project (để đường dẫn `uploads/minhchung` đúng):

```bash
# Windows
mvnw.cmd spring-boot:run
# Linux / macOS
./mvnw spring-boot:run
```

Mở:

- Danh sách nhiệm vụ: http://localhost:8080/nhiem-vu
- Trang chi tiết (đóng quỹ lớp tháng 1/2026): http://localhost:8080/nhiem-vu/1
- Hình minh chứng trực tiếp: http://localhost:8080/minhchung/bien-lai-quy-lop-thang-01-2026.png

Nhiệm vụ 3 ("Đóng quỹ lớp tháng 3 năm 2026") chưa có minh chứng, dùng để thử chức năng tải hình lên.

Chạy test: `mvnw.cmd test` (hoặc `./mvnw test`).
