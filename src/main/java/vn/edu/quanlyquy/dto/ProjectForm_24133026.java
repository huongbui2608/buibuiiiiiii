package vn.edu.quanlyquy.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;
import vn.edu.quanlyquy.entity.Project_24133026;

import java.time.LocalDate;

/**
 * Form khai báo / sửa nhiệm vụ (dùng cho cả user và admin).
 */
public class ProjectForm_24133026 {

    @NotBlank(message = "Vui lòng nhập tên nhiệm vụ")
    @Size(max = 200, message = "Tên tối đa 200 ký tự")
    private String tenProject;

    @Size(max = 1000, message = "Mô tả tối đa 1000 ký tự")
    private String moTa;

    @NotNull(message = "Vui lòng nhập số tiền")
    @Min(value = 1000, message = "Số tiền tối thiểu 1.000 VND")
    @Max(value = 1_000_000_000L, message = "Số tiền tối đa 1.000.000.000 VND")
    private Long soTien;

    @NotNull(message = "Vui lòng chọn ngày thực hiện")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate ngayThucHien;

    @NotNull(message = "Vui lòng chọn category")
    private Long categoryId;

    /** Chỉ admin dùng: người thực hiện nhiệm vụ. */
    private Long nguoiKhaiBaoId;

    /** Hình minh chứng (bắt buộc khi khai báo mới). */
    private MultipartFile hinhMinhChung;

    public static ProjectForm_24133026 tu(Project_24133026 p) {
        ProjectForm_24133026 f = new ProjectForm_24133026();
        f.setTenProject(p.getTenProject());
        f.setMoTa(p.getMoTa());
        f.setSoTien(p.getSoTien());
        f.setNgayThucHien(p.getNgayThucHien());
        f.setCategoryId(p.getCategory().getId());
        f.setNguoiKhaiBaoId(p.getNguoiKhaiBao().getId());
        return f;
    }

    public String getTenProject() { return tenProject; }
    public void setTenProject(String tenProject) { this.tenProject = tenProject; }
    public String getMoTa() { return moTa; }
    public void setMoTa(String moTa) { this.moTa = moTa; }
    public Long getSoTien() { return soTien; }
    public void setSoTien(Long soTien) { this.soTien = soTien; }
    public LocalDate getNgayThucHien() { return ngayThucHien; }
    public void setNgayThucHien(LocalDate ngayThucHien) { this.ngayThucHien = ngayThucHien; }
    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }
    public Long getNguoiKhaiBaoId() { return nguoiKhaiBaoId; }
    public void setNguoiKhaiBaoId(Long nguoiKhaiBaoId) { this.nguoiKhaiBaoId = nguoiKhaiBaoId; }
    public MultipartFile getHinhMinhChung() { return hinhMinhChung; }
    public void setHinhMinhChung(MultipartFile hinhMinhChung) { this.hinhMinhChung = hinhMinhChung; }
}
