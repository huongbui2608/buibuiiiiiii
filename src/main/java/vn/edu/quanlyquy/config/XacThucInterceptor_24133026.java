package vn.edu.quanlyquy.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import vn.edu.quanlyquy.dto.TaiKhoanSession_24133026;

/**
 * Kiểm tra đăng nhập bằng HttpSession và phân quyền theo vai trò:
 * <ul>
 *     <li>/user/**, /profile/**: phải đăng nhập (chưa đăng nhập → về trang đăng nhập)</li>
 *     <li>/user/**: chỉ vai trò USER (admin được chuyển về trang chủ admin)</li>
 *     <li>/admin/**: chỉ vai trò ADMIN (user → lỗi 403)</li>
 * </ul>
 */
@Component
public class XacThucInterceptor_24133026 implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        String duongDan = request.getRequestURI().substring(request.getContextPath().length());
        HttpSession session = request.getSession(false);
        TaiKhoanSession_24133026 tk = session == null ? null
                : (TaiKhoanSession_24133026) session.getAttribute(TaiKhoanSession_24133026.KHOA_SESSION);

        if (tk == null) {
            response.sendRedirect(request.getContextPath() + "/dang-nhap?yeuCau");
            return false;
        }
        if (duongDan.startsWith("/admin") && !tk.isAdmin()) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return false;
        }
        if (duongDan.startsWith("/user") && tk.isAdmin()) {
            response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            return false;
        }
        return true;
    }
}
