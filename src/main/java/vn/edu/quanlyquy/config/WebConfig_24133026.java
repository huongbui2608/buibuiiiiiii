package vn.edu.quanlyquy.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import vn.edu.quanlyquy.service.LuuTruMinhChungService_24133026;

@Configuration
public class WebConfig_24133026 implements WebMvcConfigurer {

    private final LuuTruMinhChungService_24133026 luuTruMinhChungService;
    private final XacThucInterceptor_24133026 xacThucInterceptor;

    public WebConfig_24133026(LuuTruMinhChungService_24133026 luuTruMinhChungService,
                              XacThucInterceptor_24133026 xacThucInterceptor) {
        this.luuTruMinhChungService = luuTruMinhChungService;
        this.xacThucInterceptor = xacThucInterceptor;
    }

    /**
     * Câu 4: công khai thư mục minh chứng trên web, file "uploads/minhchung/abc.png"
     * được truy cập qua đường dẫn "/minhchung/abc.png".
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String viTri = luuTruMinhChungService.thuMucMinhChung().toUri().toString();
        if (!viTri.endsWith("/")) {
            viTri = viTri + "/";
        }
        registry.addResourceHandler("/minhchung/**").addResourceLocations(viTri);
    }

    /** Câu 2: bảo vệ các trang cần đăng nhập bằng Session. */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(xacThucInterceptor)
                .addPathPatterns("/user/**", "/admin/**", "/profile", "/profile/**");
    }
}
