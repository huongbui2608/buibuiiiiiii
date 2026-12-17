package vn.edu.quanlyquy.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.quanlyquy.entity.Category_24133026;
import vn.edu.quanlyquy.exception.KhongTimThayException_24133026;
import vn.edu.quanlyquy.exception.NghiepVuException_24133026;
import vn.edu.quanlyquy.repository.CategoryRepository_24133026;
import vn.edu.quanlyquy.repository.ProjectRepository_24133026;
import vn.edu.quanlyquy.service.CategoryService_24133026;
import vn.edu.quanlyquy.service.ProjectService_24133026;

import java.util.List;
import java.util.Locale;

@Service
public class CategoryServiceImpl_24133026 implements CategoryService_24133026 {

    private final CategoryRepository_24133026 categoryRepository;
    private final ProjectRepository_24133026 projectRepository;

    public CategoryServiceImpl_24133026(CategoryRepository_24133026 categoryRepository,
                                        ProjectRepository_24133026 projectRepository) {
        this.categoryRepository = categoryRepository;
        this.projectRepository = projectRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Category_24133026> timKiem(String tuKhoa, int trang) {
        String kw = tuKhoa == null ? "" : tuKhoa.trim();
        PageRequest pr = PageRequest.of(Math.max(trang, 1) - 1, ProjectService_24133026.KICH_THUOC_TRANG,
                Sort.by("maCategory"));
        return categoryRepository.timKiem(kw, pr);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Category_24133026> layTatCa() {
        return categoryRepository.findAllByOrderByLoaiAscTenCategoryAsc();
    }

    @Override
    @Transactional(readOnly = true)
    public Category_24133026 layTheoId(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new KhongTimThayException_24133026("Không tìm thấy category " + id));
    }

    @Override
    @Transactional
    public Category_24133026 tao(Category_24133026 category) {
        chuanHoa(category);
        if (categoryRepository.existsByMaCategoryIgnoreCase(category.getMaCategory())) {
            throw new NghiepVuException_24133026("maCategory", "Mã category đã tồn tại");
        }
        category.setId(null);
        return categoryRepository.save(category);
    }

    @Override
    @Transactional
    public Category_24133026 capNhat(Long id, Category_24133026 duLieu) {
        Category_24133026 category = layTheoId(id);
        chuanHoa(duLieu);
        if (categoryRepository.existsByMaCategoryIgnoreCaseAndIdNot(duLieu.getMaCategory(), id)) {
            throw new NghiepVuException_24133026("maCategory", "Mã category đã tồn tại");
        }
        category.setMaCategory(duLieu.getMaCategory());
        category.setTenCategory(duLieu.getTenCategory());
        category.setLoai(duLieu.getLoai());
        category.setMoTa(duLieu.getMoTa());
        return categoryRepository.save(category);
    }

    @Override
    @Transactional
    public void xoa(Long id) {
        Category_24133026 category = layTheoId(id);
        long soNhiemVu = projectRepository.countByCategoryId(id);
        if (soNhiemVu > 0) {
            throw new NghiepVuException_24133026("Không thể xóa category \"" + category.getTenCategory()
                    + "\" vì đang có " + soNhiemVu + " nhiệm vụ sử dụng.");
        }
        categoryRepository.delete(category);
    }

    @Override
    @Transactional(readOnly = true)
    public long demNhiemVu(Long categoryId) {
        return projectRepository.countByCategoryId(categoryId);
    }

    private void chuanHoa(Category_24133026 c) {
        c.setMaCategory(c.getMaCategory().trim().toUpperCase(Locale.ROOT));
        c.setTenCategory(c.getTenCategory().trim());
        if (c.getMoTa() != null) {
            c.setMoTa(c.getMoTa().trim());
        }
    }
}
