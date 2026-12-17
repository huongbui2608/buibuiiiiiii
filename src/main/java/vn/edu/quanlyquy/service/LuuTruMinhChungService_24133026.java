package vn.edu.quanlyquy.service;

import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;

/**
 * Lưu file hình minh chứng vào thư mục web "minhchung" (truy cập qua /minhchung/&lt;tên-file&gt;).
 */
public interface LuuTruMinhChungService_24133026 {

    /** Lưu hình và trả về tên file đã lưu. */
    String luu(MultipartFile hinh);

    /** Xóa file minh chứng cũ (bỏ qua nếu không tồn tại). */
    void xoa(String tenFile);

    /** Thư mục vật lý chứa hình minh chứng. */
    Path thuMucMinhChung();
}
