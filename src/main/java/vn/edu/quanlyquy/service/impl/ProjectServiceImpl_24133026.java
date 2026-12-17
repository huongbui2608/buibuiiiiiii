package vn.edu.quanlyquy.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import vn.edu.quanlyquy.dto.ProjectForm_24133026;
import vn.edu.quanlyquy.entity.Project_24133026;
import vn.edu.quanlyquy.entity.TaiKhoan_24133026;
import vn.edu.quanlyquy.entity.TrangThaiDuyet_24133026;
import vn.edu.quanlyquy.entity.VaiTro_24133026;
import vn.edu.quanlyquy.exception.KhongTimThayException_24133026;
import vn.edu.quanlyquy.exception.NghiepVuException_24133026;
import vn.edu.quanlyquy.repository.ProjectRepository_24133026;
import vn.edu.quanlyquy.service.CategoryService_24133026;
import vn.edu.quanlyquy.service.LuuTruMinhChungService_24133026;
import vn.edu.quanlyquy.service.ProjectService_24133026;
import vn.edu.quanlyquy.service.TaiKhoanService_24133026;

import java.time.LocalDateTime;

@Service
public class ProjectServiceImpl_24133026 implements ProjectService_24133026 {

    private final ProjectRepository_24133026 projectRepository;
    private final CategoryService_24133026 categoryService;
    private final TaiKhoanService_24133026 taiKhoanService;
    private final LuuTruMinhChungService_24133026 luuTruMinhChungService;

    public ProjectServiceImpl_24133026(ProjectRepository_24133026 projectRepository,
                                       CategoryService_24133026 categoryService,
                                       TaiKhoanService_24133026 taiKhoanService,
                                       LuuTruMinhChungService_24133026 luuTruMinhChungService) {
        this.projectRepository = projectRepository;
        this.categoryService = categoryService;
        this.taiKhoanService = taiKhoanService;
        this.luuTruMinhChungService = luuTruMinhChungService;
    }

    // ===================== User =====================

    @Override
    @Transactional
    public Project_24133026 userKhaiBao(Long userId, ProjectForm_24133026 form) {
        Project_24133026 p = new Project_24133026();
        ganDuLieu(p, form);
        p.setNguoiKhaiBao(taiKhoanService.layTheoId(userId));
        p.setHinhMinhChung(luuTruMinhChungService.luu(form.getHinhMinhChung()));
        p.setTrangThai(TrangThaiDuyet_24133026.CHO_DUYET);
        return luuVaSinhMa(p);
    }

    @Override
    @Transactional
    public Project_24133026 userCapNhat(Long userId, Long projectId, ProjectForm_24133026 form) {
        Project_24133026 p = layCuaUser(userId, projectId);
        if (!p.isChoPhepUserSua()) {
            throw new NghiepVuException_24133026("Nhiệm vụ đã được duyệt, không thể sửa.");
        }
        ganDuLieu(p, form);
        thayMinhChungNeuCo(p, form);
        // Sửa xong thì gửi duyệt lại
        p.setTrangThai(TrangThaiDuyet_24133026.CHO_DUYET);
        p.setLyDoTuChoi(null);
        p.setNgayDuyet(null);
        p.setNguoiDuyet(null);
        return projectRepository.save(p);
    }

    @Override
    @Transactional
    public void userXoa(Long userId, Long projectId) {
        Project_24133026 p = layCuaUser(userId, projectId);
        if (!p.isChoPhepUserSua()) {
            throw new NghiepVuException_24133026("Nhiệm vụ đã được duyệt, không thể xóa.");
        }
        projectRepository.delete(p);
        luuTruMinhChungService.xoa(p.getHinhMinhChung());
    }

    @Override
    @Transactional(readOnly = true)
    public Project_24133026 layCuaUser(Long userId, Long projectId) {
        Project_24133026 p = layTheoId(projectId);
        if (!p.getNguoiKhaiBao().getId().equals(userId)) {
            // Không tiết lộ nhiệm vụ của người khác
            throw new KhongTimThayException_24133026("Không tìm thấy nhiệm vụ " + projectId);
        }
        return p;
    }

    // ===================== Admin =====================

    @Override
    @Transactional(readOnly = true)
    public Project_24133026 layTheoId(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new KhongTimThayException_24133026("Không tìm thấy nhiệm vụ " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Project_24133026> timKiem(String tuKhoa, TrangThaiDuyet_24133026 trangThai, int trang) {
        String kw = tuKhoa == null ? "" : tuKhoa.trim();
        PageRequest pr = PageRequest.of(Math.max(trang, 1) - 1, KICH_THUOC_TRANG,
                Sort.by(Sort.Direction.DESC, "ngayKhaiBao").and(Sort.by(Sort.Direction.DESC, "id")));
        return projectRepository.timKiem(kw, trangThai, pr);
    }

    @Override
    @Transactional
    public Project_24133026 duyet(Long id, Long adminId) {
        Project_24133026 p = layTheoId(id);
        if (p.getTrangThai() == TrangThaiDuyet_24133026.DA_DUYET) {
            throw new NghiepVuException_24133026("Nhiệm vụ đã được duyệt trước đó.");
        }
        p.setTrangThai(TrangThaiDuyet_24133026.DA_DUYET);
        p.setLyDoTuChoi(null);
        p.setNgayDuyet(LocalDateTime.now());
        p.setNguoiDuyet(taiKhoanService.layTheoId(adminId));
        return projectRepository.save(p);
    }

    @Override
    @Transactional
    public Project_24133026 tuChoi(Long id, Long adminId, String lyDo) {
        if (!StringUtils.hasText(lyDo)) {
            throw new NghiepVuException_24133026("lyDo", "Vui lòng nhập lý do từ chối");
        }
        if (lyDo.trim().length() > 500) {
            throw new NghiepVuException_24133026("lyDo", "Lý do tối đa 500 ký tự");
        }
        Project_24133026 p = layTheoId(id);
        p.setTrangThai(TrangThaiDuyet_24133026.TU_CHOI);
        p.setLyDoTuChoi(lyDo.trim());
        p.setNgayDuyet(LocalDateTime.now());
        p.setNguoiDuyet(taiKhoanService.layTheoId(adminId));
        return projectRepository.save(p);
    }

    @Override
    @Transactional
    public Project_24133026 adminTao(Long adminId, ProjectForm_24133026 form) {
        if (form.getNguoiKhaiBaoId() == null) {
            throw new NghiepVuException_24133026("nguoiKhaiBaoId", "Vui lòng chọn thành viên");
        }
        Project_24133026 p = new Project_24133026();
        ganDuLieu(p, form);
        p.setNguoiKhaiBao(layThanhVien(form.getNguoiKhaiBaoId()));
        p.setHinhMinhChung(luuTruMinhChungService.luu(form.getHinhMinhChung()));
        p.setTrangThai(TrangThaiDuyet_24133026.DA_DUYET);
        p.setNgayDuyet(LocalDateTime.now());
        p.setNguoiDuyet(taiKhoanService.layTheoId(adminId));
        return luuVaSinhMa(p);
    }

    @Override
    @Transactional
    public Project_24133026 adminCapNhat(Long id, ProjectForm_24133026 form) {
        Project_24133026 p = layTheoId(id);
        ganDuLieu(p, form);
        if (form.getNguoiKhaiBaoId() != null) {
            p.setNguoiKhaiBao(layThanhVien(form.getNguoiKhaiBaoId()));
        }
        thayMinhChungNeuCo(p, form);
        return projectRepository.save(p);
    }

    @Override
    @Transactional(readOnly = true)
    public long demChoDuyet() {
        return projectRepository.countByTrangThai(TrangThaiDuyet_24133026.CHO_DUYET);
    }

    @Override
    @Transactional
    public void adminXoa(Long id) {
        Project_24133026 p = layTheoId(id);
        projectRepository.delete(p);
        luuTruMinhChungService.xoa(p.getHinhMinhChung());
    }

    // ===================== Công khai =====================

    @Override
    @Transactional(readOnly = true)
    public Page<Project_24133026> timDaDuyet(String tuKhoa, int trang) {
        String kw = tuKhoa == null ? "" : tuKhoa.trim();
        PageRequest pr = PageRequest.of(Math.max(trang, 1) - 1, KICH_THUOC_TRANG,
                Sort.by(Sort.Direction.DESC, "ngayThucHien").and(Sort.by(Sort.Direction.DESC, "id")));
        return projectRepository.timDaDuyet(kw, pr);
    }

    // ===================== Hỗ trợ =====================

    private void ganDuLieu(Project_24133026 p, ProjectForm_24133026 form) {
        p.setTenProject(form.getTenProject().trim());
        p.setMoTa(StringUtils.hasText(form.getMoTa()) ? form.getMoTa().trim() : null);
        p.setSoTien(form.getSoTien());
        p.setNgayThucHien(form.getNgayThucHien());
        p.setCategory(categoryService.layTheoId(form.getCategoryId()));
    }

    private void thayMinhChungNeuCo(Project_24133026 p, ProjectForm_24133026 form) {
        if (form.getHinhMinhChung() != null && !form.getHinhMinhChung().isEmpty()) {
            String cu = p.getHinhMinhChung();
            p.setHinhMinhChung(luuTruMinhChungService.luu(form.getHinhMinhChung()));
            luuTruMinhChungService.xoa(cu);
        }
    }

    private TaiKhoan_24133026 layThanhVien(Long id) {
        TaiKhoan_24133026 tk = taiKhoanService.layTheoId(id);
        if (tk.getVaiTro() != VaiTro_24133026.USER) {
            throw new NghiepVuException_24133026("nguoiKhaiBaoId", "Chỉ chọn được tài khoản thành viên");
        }
        return tk;
    }

    /** Lưu để có id rồi sinh mã NV00001. */
    private Project_24133026 luuVaSinhMa(Project_24133026 p) {
        Project_24133026 daLuu = projectRepository.save(p);
        daLuu.setMaProject(String.format("NV%05d", daLuu.getId()));
        return projectRepository.save(daLuu);
    }
}
