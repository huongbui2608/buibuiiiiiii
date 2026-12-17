package vn.edu.quanlyquy.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.edu.quanlyquy.entity.Category_24133026;

import java.util.List;

@Repository
public interface CategoryRepository_24133026 extends JpaRepository<Category_24133026, Long> {

    /** Tìm theo mã hoặc tên (không phân biệt hoa thường), có phân trang. */
    @Query("""
            select c from Category c
            where :tuKhoa = ''
               or lower(c.maCategory) like lower(concat('%', :tuKhoa, '%'))
               or lower(c.tenCategory) like lower(concat('%', :tuKhoa, '%'))
            """)
    Page<Category_24133026> timKiem(@Param("tuKhoa") String tuKhoa, Pageable pageable);

    boolean existsByMaCategoryIgnoreCase(String maCategory);

    boolean existsByMaCategoryIgnoreCaseAndIdNot(String maCategory, Long id);

    List<Category_24133026> findAllByOrderByLoaiAscTenCategoryAsc();
}
