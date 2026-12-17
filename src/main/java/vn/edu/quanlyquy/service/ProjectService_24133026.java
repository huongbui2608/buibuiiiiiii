package vn.edu.quanlyquy.service;

import org.springframework.data.domain.Page;
import vn.edu.quanlyquy.dto.ProjectForm_24133026;
import vn.edu.quanlyquy.entity.Project_24133026;
import vn.edu.quanlyquy.entity.TrangThaiDuyet_24133026;

public interface ProjectService_24133026 {

    /** Số nhiệm vụ mỗi trang. */
    int KICH_THUOC_TRANG = 10;

    // ----- User -----

    /** User khai báo nhiệm vụ mới (bắt buộc có hình minh chứng), trạng thái Chờ duyệt. */
    Project_24133026 userKhaiBao(Long userId, ProjectForm_24133026 form);

    /** User sửa nhiệm vụ của mình (khi Chờ duyệt / Từ chối); sau khi sửa quay về Chờ duyệt. */
    Project_24133026 userCapNhat(Long userId, Long projectId, ProjectForm_24133026 form);

    void userXoa(Long userId, Long projectId);

    /** Chi tiết nhiệm vụ của chính user (404 nếu không phải của user). */
    Project_24133026 layCuaUser(Long userId, Long projectId);

    // ----- Admin -----

    Project_24133026 layTheoId(Long id);

    /** Tìm theo mã hoặc tên, lọc trạng thái; {@code trang} bắt đầu từ 1. */
    Page<Project_24133026> timKiem(String tuKhoa, TrangThaiDuyet_24133026 trangThai, int trang);

    Project_24133026 duyet(Long id, Long adminId);

    Project_24133026 tuChoi(Long id, Long adminId, String lyDo);

    /** Admin tạo nhiệm vụ cho một thành viên (tự động Đã duyệt). */
    Project_24133026 adminTao(Long adminId, ProjectForm_24133026 form);

    /** Số nhiệm vụ đang chờ duyệt (toàn hệ thống). */
    long demChoDuyet();

    Project_24133026 adminCapNhat(Long id, ProjectForm_24133026 form);

    void adminXoa(Long id);

    // ----- Công khai -----

    /** Trang "Sản phẩm": nhiệm vụ đã duyệt. */
    Page<Project_24133026> timDaDuyet(String tuKhoa, int trang);
}
