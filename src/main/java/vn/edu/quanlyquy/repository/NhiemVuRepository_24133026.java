package vn.edu.quanlyquy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.quanlyquy.entity.NhiemVu_24133026;

import java.util.List;

@Repository
public interface NhiemVuRepository_24133026 extends JpaRepository<NhiemVu_24133026, Long> {

    List<NhiemVu_24133026> findAllByOrderByHanHoanThanhAsc();
}
