package vn.edu.quanlyquy.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.edu.quanlyquy.entity.Project_24133026;
import vn.edu.quanlyquy.entity.TrangThaiDuyet_24133026;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ProjectRepository_24133026 extends JpaRepository<Project_24133026, Long> {

    /** Admin: tìm theo mã hoặc tên nhiệm vụ, lọc theo trạng thái (null = tất cả), có phân trang. */
    @Query("""
            select p from Project p
            where (:tuKhoa = ''
                   or lower(p.maProject) like lower(concat('%', :tuKhoa, '%'))
                   or lower(p.tenProject) like lower(concat('%', :tuKhoa, '%')))
              and (:trangThai is null or p.trangThai = :trangThai)
            """)
    Page<Project_24133026> timKiem(@Param("tuKhoa") String tuKhoa,
                                   @Param("trangThai") TrangThaiDuyet_24133026 trangThai,
                                   Pageable pageable);

    /** Trang "Sản phẩm": các nhiệm vụ đã duyệt, tìm theo mã hoặc tên. */
    @Query("""
            select p from Project p
            where p.trangThai = vn.edu.quanlyquy.entity.TrangThaiDuyet_24133026.DA_DUYET
              and (:tuKhoa = ''
                   or lower(p.maProject) like lower(concat('%', :tuKhoa, '%'))
                   or lower(p.tenProject) like lower(concat('%', :tuKhoa, '%')))
            """)
    Page<Project_24133026> timDaDuyet(@Param("tuKhoa") String tuKhoa, Pageable pageable);

    /** Dashboard user: nhiệm vụ của một user trong khoảng ngày. */
    List<Project_24133026> findByNguoiKhaiBaoIdAndNgayThucHienBetweenOrderByNgayThucHienDesc(
            Long nguoiKhaiBaoId, LocalDate tuNgay, LocalDate denNgay);

    /** Dashboard admin: mọi nhiệm vụ trong khoảng ngày. */
    List<Project_24133026> findByNgayThucHienBetweenOrderByNgayThucHienDesc(LocalDate tuNgay, LocalDate denNgay);

    long countByCategoryId(Long categoryId);

    long countByTrangThai(TrangThaiDuyet_24133026 trangThai);
}
