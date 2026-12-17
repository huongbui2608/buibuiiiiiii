package vn.edu.quanlyquy.exception;

/**
 * Vi phạm quy tắc nghiệp vụ (trùng tên đăng nhập, category đang được dùng...).
 * {@code truong} là tên trường trên form để hiển thị lỗi ngay cạnh ô nhập (có thể null).
 */
public class NghiepVuException_24133026 extends RuntimeException {

    private final String truong;

    public NghiepVuException_24133026(String message) {
        this(null, message);
    }

    public NghiepVuException_24133026(String truong, String message) {
        super(message);
        this.truong = truong;
    }

    public String getTruong() {
        return truong;
    }
}
