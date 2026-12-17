package vn.edu.quanlyquy.service;

import org.springframework.data.domain.Page;
import vn.edu.quanlyquy.entity.Category_24133026;

import java.util.List;

public interface CategoryService_24133026 {

    /** Tìm theo mã hoặc tên; {@code trang} bắt đầu từ 1, 10 dòng mỗi trang. */
    Page<Category_24133026> timKiem(String tuKhoa, int trang);

    List<Category_24133026> layTatCa();

    Category_24133026 layTheoId(Long id);

    Category_24133026 tao(Category_24133026 category);

    Category_24133026 capNhat(Long id, Category_24133026 category);

    /** Xóa category; không cho xóa nếu đang có nhiệm vụ dùng. */
    void xoa(Long id);

    long demNhiemVu(Long categoryId);
}
