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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Loại nhiệm vụ của quỹ, ví dụ "Đóng quỹ lớp hàng tháng" (THU) hay "Chi hoạt động lớp" (CHI).
 */
@Entity(name = "Category")
@Table(name = "category")
public class Category_24133026 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Vui lòng nhập mã category")
    @Size(max = 20, message = "Mã tối đa 20 ký tự")
    @Pattern(regexp = "^[A-Za-z0-9_-]*$", message = "Mã chỉ gồm chữ không dấu, số, '-' hoặc '_'")
    @Column(name = "ma_category", nullable = false, unique = true, length = 20)
    private String maCategory;

    @NotBlank(message = "Vui lòng nhập tên category")
    @Size(max = 100, message = "Tên tối đa 100 ký tự")
    @Column(name = "ten_category", nullable = false, length = 100)
    private String tenCategory;

    @NotNull(message = "Vui lòng chọn loại")
    @Enumerated(EnumType.STRING)
    @Column(name = "loai", nullable = false, length = 5)
    private LoaiCategory_24133026 loai;

    @Size(max = 500, message = "Mô tả tối đa 500 ký tự")
    @Column(name = "mo_ta", length = 500)
    private String moTa;

    public Category_24133026() {
    }

    public Category_24133026(String maCategory, String tenCategory, LoaiCategory_24133026 loai, String moTa) {
        this.maCategory = maCategory;
        this.tenCategory = tenCategory;
        this.loai = loai;
        this.moTa = moTa;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getMaCategory() { return maCategory; }
    public void setMaCategory(String maCategory) { this.maCategory = maCategory; }
    public String getTenCategory() { return tenCategory; }
    public void setTenCategory(String tenCategory) { this.tenCategory = tenCategory; }
    public LoaiCategory_24133026 getLoai() { return loai; }
    public void setLoai(LoaiCategory_24133026 loai) { this.loai = loai; }
    public String getMoTa() { return moTa; }
    public void setMoTa(String moTa) { this.moTa = moTa; }
}
