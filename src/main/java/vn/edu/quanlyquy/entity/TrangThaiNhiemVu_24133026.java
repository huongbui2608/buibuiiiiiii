package vn.edu.quanlyquy.entity;

/**
 * Trạng thái của một nhiệm vụ.
 */
public enum TrangThaiNhiemVu_24133026 {

    CHUA_THUC_HIEN("Chưa thực hiện"),
    DANG_THUC_HIEN("Đang thực hiện"),
    HOAN_THANH("Hoàn thành");

    private final String tenHienThi;

    TrangThaiNhiemVu_24133026(String tenHienThi) {
        this.tenHienThi = tenHienThi;
    }

    public String getTenHienThi() {
        return tenHienThi;
    }
}
