package vn.edu.quanlyquy.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.quanlyquy.dto.ThongKeDashboard_24133026;
import vn.edu.quanlyquy.dto.ThongKeNhom_24133026;
import vn.edu.quanlyquy.entity.LoaiCategory_24133026;
import vn.edu.quanlyquy.entity.Project_24133026;
import vn.edu.quanlyquy.entity.TrangThaiDuyet_24133026;
import vn.edu.quanlyquy.exception.NghiepVuException_24133026;
import vn.edu.quanlyquy.repository.ProjectRepository_24133026;
import vn.edu.quanlyquy.service.DashboardService_24133026;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@Service
public class DashboardServiceImpl_24133026 implements DashboardService_24133026 {

    private static final LocalDate NGAY_NHO_NHAT = LocalDate.of(1900, 1, 1);
    private static final LocalDate NGAY_LON_NHAT = LocalDate.of(9999, 12, 31);
    private static final DateTimeFormatter DINH_DANG_THANG = DateTimeFormatter.ofPattern("MM/yyyy");

    private final ProjectRepository_24133026 projectRepository;

    public DashboardServiceImpl_24133026(ProjectRepository_24133026 projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public ThongKeDashboard_24133026 thongKeUser(Long userId, LocalDate tuNgay, LocalDate denNgay) {
        kiemTraKhoangNgay(tuNgay, denNgay);
        List<Project_24133026> ds = projectRepository.findByNguoiKhaiBaoIdAndNgayThucHienBetweenOrderByNgayThucHienDesc(
                userId, tuNgay != null ? tuNgay : NGAY_NHO_NHAT, denNgay != null ? denNgay : NGAY_LON_NHAT);
        return tinh(tuNgay, denNgay, ds);
    }

    @Override
    @Transactional(readOnly = true)
    public ThongKeDashboard_24133026 thongKeToanQuy(LocalDate tuNgay, LocalDate denNgay) {
        kiemTraKhoangNgay(tuNgay, denNgay);
        List<Project_24133026> ds = projectRepository.findByNgayThucHienBetweenOrderByNgayThucHienDesc(
                tuNgay != null ? tuNgay : NGAY_NHO_NHAT, denNgay != null ? denNgay : NGAY_LON_NHAT);
        return tinh(tuNgay, denNgay, ds);
    }

    private void kiemTraKhoangNgay(LocalDate tuNgay, LocalDate denNgay) {
        if (tuNgay != null && denNgay != null && tuNgay.isAfter(denNgay)) {
            throw new NghiepVuException_24133026("Ngày bắt đầu phải trước hoặc bằng ngày kết thúc.");
        }
    }

    private ThongKeDashboard_24133026 tinh(LocalDate tuNgay, LocalDate denNgay, List<Project_24133026> ds) {
        long choDuyet = 0, daDuyet = 0, tuChoi = 0, tongThu = 0, tongChi = 0, tienChoDuyet = 0;

        // Theo category: giữ thứ tự xuất hiện, sau đó sắp theo tên
        Map<Long, long[]> theoCategory = new LinkedHashMap<>();
        Map<Long, String[]> tenCategory = new LinkedHashMap<>();
        Map<YearMonth, long[]> theoThang = new TreeMap<>(Comparator.reverseOrder());

        for (Project_24133026 p : ds) {
            boolean laThu = p.getCategory().getLoai() == LoaiCategory_24133026.THU;
            long tien = p.getSoTien();

            switch (p.getTrangThai()) {
                case CHO_DUYET -> { choDuyet++; tienChoDuyet += tien; }
                case DA_DUYET -> daDuyet++;
                case TU_CHOI -> tuChoi++;
            }
            long thuDuyet = 0, chiDuyet = 0;
            if (p.getTrangThai() == TrangThaiDuyet_24133026.DA_DUYET) {
                if (laThu) { tongThu += tien; thuDuyet = tien; } else { tongChi += tien; chiDuyet = tien; }
            }

            long[] c = theoCategory.computeIfAbsent(p.getCategory().getId(), k -> new long[3]);
            c[0]++; c[1] += thuDuyet; c[2] += chiDuyet;
            tenCategory.putIfAbsent(p.getCategory().getId(),
                    new String[]{p.getCategory().getTenCategory(), p.getCategory().getLoai().getTenHienThi()});

            long[] t = theoThang.computeIfAbsent(YearMonth.from(p.getNgayThucHien()), k -> new long[3]);
            t[0]++; t[1] += thuDuyet; t[2] += chiDuyet;
        }

        List<ThongKeNhom_24133026> dsCategory = new ArrayList<>();
        theoCategory.forEach((id, v) -> dsCategory.add(new ThongKeNhom_24133026(
                tenCategory.get(id)[0], tenCategory.get(id)[1], v[0], v[1], v[2])));
        dsCategory.sort(Comparator.comparing(ThongKeNhom_24133026::loai).thenComparing(ThongKeNhom_24133026::ten));

        List<ThongKeNhom_24133026> dsThang = new ArrayList<>();
        theoThang.forEach((thang, v) -> dsThang.add(new ThongKeNhom_24133026(
                thang.format(DINH_DANG_THANG), "", v[0], v[1], v[2])));

        return new ThongKeDashboard_24133026(tuNgay, denNgay, ds.size(), choDuyet, daDuyet, tuChoi,
                tongThu, tongChi, tienChoDuyet, dsCategory, dsThang, ds);
    }
}
