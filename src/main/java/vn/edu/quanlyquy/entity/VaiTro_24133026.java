package vn.edu.quanlyquy.entity;

public enum VaiTro_24133026 {

    USER("Thành viên"),
    ADMIN("Quản trị viên");

    private final String tenHienThi;

    VaiTro_24133026(String tenHienThi) {
        this.tenHienThi = tenHienThi;
    }

    public String getTenHienThi() {
        return tenHienThi;
    }
}
