package vn.edu.quanlyquy.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import vn.edu.quanlyquy.entity.NhiemVu_24133026;
import vn.edu.quanlyquy.exception.KhongTimThayNhiemVuException_24133026;
import vn.edu.quanlyquy.repository.NhiemVuRepository_24133026;
import vn.edu.quanlyquy.service.LuuTruMinhChungService_24133026;
import vn.edu.quanlyquy.service.NhiemVuService_24133026;

import java.util.List;

@Service
public class NhiemVuServiceImpl_24133026 implements NhiemVuService_24133026 {

    private final NhiemVuRepository_24133026 nhiemVuRepository;
    private final LuuTruMinhChungService_24133026 luuTruMinhChungService;

    public NhiemVuServiceImpl_24133026(NhiemVuRepository_24133026 nhiemVuRepository,
                                       LuuTruMinhChungService_24133026 luuTruMinhChungService) {
        this.nhiemVuRepository = nhiemVuRepository;
        this.luuTruMinhChungService = luuTruMinhChungService;
    }

    @Override
    @Transactional(readOnly = true)
    public List<NhiemVu_24133026> layTatCa() {
        return nhiemVuRepository.findAllByOrderByHanHoanThanhAsc();
    }

    @Override
    @Transactional(readOnly = true)
    public NhiemVu_24133026 layTheoId(Long id) {
        return nhiemVuRepository.findById(id)
                .orElseThrow(() -> new KhongTimThayNhiemVuException_24133026(id));
    }

    @Override
    @Transactional
    public NhiemVu_24133026 capNhatMinhChung(Long id, MultipartFile hinh, String loaiMinhChung) {
        NhiemVu_24133026 nhiemVu = layTheoId(id);
        String tenFile = luuTruMinhChungService.luu(id, hinh);
        nhiemVu.setHinhMinhChung(tenFile);
        if (StringUtils.hasText(loaiMinhChung)) {
            nhiemVu.setLoaiMinhChung(loaiMinhChung.trim());
        }
        return nhiemVuRepository.save(nhiemVu);
    }
}
