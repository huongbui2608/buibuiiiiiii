package vn.edu.quanlyquy.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import vn.edu.quanlyquy.service.LuuTruMinhChungService_24133026;

/**
 * Công khai thư mục minh chứng trên web: file "uploads/minhchung/abc.png"
 * được truy cập qua đường dẫn "/minhchung/abc.png".
 */
@Configuration
public class WebConfig_24133026 implements WebMvcConfigurer {

    private final LuuTruMinhChungService_24133026 luuTruMinhChungService;

    public WebConfig_24133026(LuuTruMinhChungService_24133026 luuTruMinhChungService) {
        this.luuTruMinhChungService = luuTruMinhChungService;
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String viTri = luuTruMinhChungService.thuMucMinhChung().toUri().toString();
        if (!viTri.endsWith("/")) {
            viTri = viTri + "/";
        }
        registry.addResourceHandler("/minhchung/**").addResourceLocations(viTri);
    }
}
