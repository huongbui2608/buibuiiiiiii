package vn.edu.quanlyquy.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Một nhiệm vụ của quỹ do thành viên khai báo, ví dụ "Đóng quỹ lớp tháng 1 năm 2026".
 * Hình minh chứng (biên lai chuyển tiền, hóa đơn...) lưu thành file trong thư mục web
 * "minhchung"; cột {@code hinh_minh_chung} chỉ lưu tên file.
 * Admin duyệt hoặc từ chối (kèm lý do) nhiệm vụ.
 */
@Entity(name = "Project")
@Table(name = "project")
public class Project_24133026 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Mã nhiệm vụ, sinh tự động dạng NV00001. */
    @Column(name = "ma_project", unique = true, length = 20)
    private String maProject;

    @Column(name = "ten_project", nullable = false, length = 200)
    private String tenProject;

    @Column(name = "mo_ta", length = 1000)
    private String moTa;

    /** Số tiền (VND). */
    @Column(name = "so_tien", nullable = false)
    private Long soTien;

    @Column(name = "ngay_thuc_hien", nullable = false)
    private LocalDate ngayThucHien;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private Category_24133026 category;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "nguoi_khai_bao_id", nullable = false)
    private TaiKhoan_24133026 nguoiKhaiBao;

    @Column(name = "hinh_minh_chung", length = 255)
    private String hinhMinhChung;

    @Enumerated(EnumType.STRING)
    @Column(name = "trang_thai", nullable = false, length = 10)
    private TrangThaiDuyet_24133026 trangThai = TrangThaiDuyet_24133026.CHO_DUYET;

    @Column(name = "ly_do_tu_choi", length = 500)
    private String lyDoTuChoi;

    @Column(name = "ngay_khai_bao", nullable = false)
    private LocalDateTime ngayKhaiBao = LocalDateTime.now();

    @Column(name = "ngay_duyet")
    private LocalDateTime ngayDuyet;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "nguoi_duyet_id")
    private TaiKhoan_24133026 nguoiDuyet;

    /** Đường dẫn web tới hình minh chứng, hoặc null nếu chưa có. */
    public String getDuongDanMinhChung() {
        return (hinhMinhChung == null || hinhMinhChung.isBlank()) ? null : "/minhchung/" + hinhMinhChung;
    }

    /** User chỉ được sửa/xóa khi nhiệm vụ còn chờ duyệt hoặc đã bị từ chối. */
    public boolean isChoPhepUserSua() {
        return trangThai == TrangThaiDuyet_24133026.CHO_DUYET || trangThai == TrangThaiDuyet_24133026.TU_CHOI;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getMaProject() { return maProject; }
    public void setMaProject(String maProject) { this.maProject = maProject; }
    public String getTenProject() { return tenProject; }
    public void setTenProject(String tenProject) { this.tenProject = tenProject; }
    public String getMoTa() { return moTa; }
    public void setMoTa(String moTa) { this.moTa = moTa; }
    public Long getSoTien() { return soTien; }
    public void setSoTien(Long soTien) { this.soTien = soTien; }
    public LocalDate getNgayThucHien() { return ngayThucHien; }
    public void setNgayThucHien(LocalDate ngayThucHien) { this.ngayThucHien = ngayThucHien; }
    public Category_24133026 getCategory() { return category; }
    public void setCategory(Category_24133026 category) { this.category = category; }
    public TaiKhoan_24133026 getNguoiKhaiBao() { return nguoiKhaiBao; }
    public void setNguoiKhaiBao(TaiKhoan_24133026 nguoiKhaiBao) { this.nguoiKhaiBao = nguoiKhaiBao; }
    public String getHinhMinhChung() { return hinhMinhChung; }
    public void setHinhMinhChung(String hinhMinhChung) { this.hinhMinhChung = hinhMinhChung; }
    public TrangThaiDuyet_24133026 getTrangThai() { return trangThai; }
    public void setTrangThai(TrangThaiDuyet_24133026 trangThai) { this.trangThai = trangThai; }
    public String getLyDoTuChoi() { return lyDoTuChoi; }
    public void setLyDoTuChoi(String lyDoTuChoi) { this.lyDoTuChoi = lyDoTuChoi; }
    public LocalDateTime getNgayKhaiBao() { return ngayKhaiBao; }
    public void setNgayKhaiBao(LocalDateTime ngayKhaiBao) { this.ngayKhaiBao = ngayKhaiBao; }
    public LocalDateTime getNgayDuyet() { return ngayDuyet; }
    public void setNgayDuyet(LocalDateTime ngayDuyet) { this.ngayDuyet = ngayDuyet; }
    public TaiKhoan_24133026 getNguoiDuyet() { return nguoiDuyet; }
    public void setNguoiDuyet(TaiKhoan_24133026 nguoiDuyet) { this.nguoiDuyet = nguoiDuyet; }
}
