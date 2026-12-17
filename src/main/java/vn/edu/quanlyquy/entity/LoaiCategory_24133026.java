package vn.edu.quanlyquy.entity;

/**
 * Category thuộc khoản THU (thành viên đóng vào quỹ) hay CHI (chi tiêu từ quỹ).
 */
public enum LoaiCategory_24133026 {

    THU("Khoản thu"),
    CHI("Khoản chi");

    private final String tenHienThi;

    LoaiCategory_24133026(String tenHienThi) {
        this.tenHienThi = tenHienThi;
    }

    public String getTenHienThi() {
        return tenHienThi;
    }
}
