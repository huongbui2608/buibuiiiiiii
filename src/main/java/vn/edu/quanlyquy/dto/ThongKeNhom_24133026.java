package vn.edu.quanlyquy.dto;

/**
 * Một dòng thống kê theo nhóm (theo category hoặc theo tháng).
 *
 * @param ten       tên nhóm (tên category hoặc "MM/yyyy")
 * @param loai      "Khoản thu"/"Khoản chi" (để trống khi thống kê theo tháng)
 * @param soNhiemVu số nhiệm vụ trong nhóm
 * @param tongThu   tổng tiền thu đã duyệt
 * @param tongChi   tổng tiền chi đã duyệt
 */
public record ThongKeNhom_24133026(String ten, String loai, long soNhiemVu, long tongThu, long tongChi) {
}
