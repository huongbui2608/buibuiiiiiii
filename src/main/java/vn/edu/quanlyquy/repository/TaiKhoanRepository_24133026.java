package vn.edu.quanlyquy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.quanlyquy.entity.TaiKhoan_24133026;
import vn.edu.quanlyquy.entity.VaiTro_24133026;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaiKhoanRepository_24133026 extends JpaRepository<TaiKhoan_24133026, Long> {

    Optional<TaiKhoan_24133026> findByTenDangNhap(String tenDangNhap);

    boolean existsByTenDangNhap(String tenDangNhap);

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);

    List<TaiKhoan_24133026> findByVaiTroOrderByHoTenAsc(VaiTro_24133026 vaiTro);

    long countByVaiTro(VaiTro_24133026 vaiTro);
}
