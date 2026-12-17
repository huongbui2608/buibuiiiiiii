package vn.edu.quanlyquy.service;

import org.springframework.web.multipart.MultipartFile;
import vn.edu.quanlyquy.entity.NhiemVu_24133026;

import java.util.List;

public interface NhiemVuService_24133026 {

    List<NhiemVu_24133026> layTatCa();

    /**
     * Lấy chi tiết một nhiệm vụ.
     *
     * @throws vn.edu.quanlyquy.exception.KhongTimThayNhiemVuException_24133026 nếu không có nhiệm vụ
     */
    NhiemVu_24133026 layTheoId(Long id);

    /**
     * Lưu hình minh chứng vào thư mục web "minhchung" và gắn vào nhiệm vụ.
     */
    NhiemVu_24133026 capNhatMinhChung(Long id, MultipartFile hinh, String loaiMinhChung);
}
