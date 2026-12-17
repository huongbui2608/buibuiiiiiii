package vn.edu.quanlyquy.entity;

/**
 * Trạng thái duyệt của một nhiệm vụ (Project) do user khai báo.
 */
public enum TrangThaiDuyet_24133026 {

    CHO_DUYET("Chờ duyệt"),
    DA_DUYET("Đã duyệt"),
    TU_CHOI("Từ chối");

    private final String tenHienThi;

    TrangThaiDuyet_24133026(String tenHienThi) {
        this.tenHienThi = tenHienThi;
    }

    public String getTenHienThi() {
        return tenHienThi;
    }
}
