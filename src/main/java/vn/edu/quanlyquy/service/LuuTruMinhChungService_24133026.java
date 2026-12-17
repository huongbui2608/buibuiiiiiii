package vn.edu.quanlyquy.service;

import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;

/**
 * Lưu file hình minh chứng vào thư mục web "minhchung".
 */
public interface LuuTruMinhChungService_24133026 {

    /**
     * Lưu hình minh chứng của nhiệm vụ và trả về tên file đã lưu.
     */
    String luu(Long idNhiemVu, MultipartFile hinh);

    /** Thư mục vật lý chứa hình minh chứng. */
    Path thuMucMinhChung();
}
