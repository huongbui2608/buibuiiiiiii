package vn.edu.quanlyquy.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

/**
 * Một nhiệm vụ (công việc) cần thực hiện, ví dụ: đóng quỹ lớp tháng 1 năm 2026.
 * Hình minh chứng của nhiệm vụ được lưu thành file trong thư mục web "minhchung",
 * cột {@code hinhMinhChung} chỉ lưu tên file.
 */
@Entity
@Table(name = "nhiem_vu")
public class NhiemVu_24133026 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "ten_nhiem_vu", nullable = false, length = 200)
    private String tenNhiemVu;

    @Column(name = "mo_ta", length = 1000)
    private String moTa;

    @Column(name = "han_hoan_thanh")
    private LocalDate hanHoanThanh;

    @Column(name = "ngay_hoan_thanh")
    private LocalDate ngayHoanThanh;

    /** Số tiền (VND) gắn với nhiệm vụ, nếu có. */
    @Column(name = "so_tien")
    private Long soTien;

    @Enumerated(EnumType.STRING)
    @Column(name = "trang_thai", nullable = false, length = 30)
    private TrangThaiNhiemVu_24133026 trangThai = TrangThaiNhiemVu_24133026.CHUA_THUC_HIEN;

    /** Loại minh chứng, ví dụ: "Biên lai chuyển tiền". */
    @Column(name = "loai_minh_chung", length = 100)
    private String loaiMinhChung;

    /** Tên file hình minh chứng trong thư mục web "minhchung". */
    @Column(name = "hinh_minh_chung", length = 255)
    private String hinhMinhChung;

    public NhiemVu_24133026() {
    }

    public NhiemVu_24133026(String tenNhiemVu, String moTa, LocalDate hanHoanThanh, LocalDate ngayHoanThanh,
                            Long soTien, TrangThaiNhiemVu_24133026 trangThai,
                            String loaiMinhChung, String hinhMinhChung) {
        this.tenNhiemVu = tenNhiemVu;
        this.moTa = moTa;
        this.hanHoanThanh = hanHoanThanh;
        this.ngayHoanThanh = ngayHoanThanh;
        this.soTien = soTien;
        this.trangThai = trangThai;
        this.loaiMinhChung = loaiMinhChung;
        this.hinhMinhChung = hinhMinhChung;
    }

    /** Đường dẫn web tới hình minh chứng, hoặc null nếu chưa có. */
    public String getDuongDanMinhChung() {
        return (hinhMinhChung == null || hinhMinhChung.isBlank()) ? null : "/minhchung/" + hinhMinhChung;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTenNhiemVu() {
        return tenNhiemVu;
    }

    public void setTenNhiemVu(String tenNhiemVu) {
        this.tenNhiemVu = tenNhiemVu;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    public LocalDate getHanHoanThanh() {
        return hanHoanThanh;
    }

    public void setHanHoanThanh(LocalDate hanHoanThanh) {
        this.hanHoanThanh = hanHoanThanh;
    }

    public LocalDate getNgayHoanThanh() {
        return ngayHoanThanh;
    }

    public void setNgayHoanThanh(LocalDate ngayHoanThanh) {
        this.ngayHoanThanh = ngayHoanThanh;
    }

    public Long getSoTien() {
        return soTien;
    }

    public void setSoTien(Long soTien) {
        this.soTien = soTien;
    }

    public TrangThaiNhiemVu_24133026 getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(TrangThaiNhiemVu_24133026 trangThai) {
        this.trangThai = trangThai;
    }

    public String getLoaiMinhChung() {
        return loaiMinhChung;
    }

    public void setLoaiMinhChung(String loaiMinhChung) {
        this.loaiMinhChung = loaiMinhChung;
    }

    public String getHinhMinhChung() {
        return hinhMinhChung;
    }

    public void setHinhMinhChung(String hinhMinhChung) {
        this.hinhMinhChung = hinhMinhChung;
    }
}
