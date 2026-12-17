package vn.edu.quanlyquy.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Mã hóa mật khẩu bằng BCrypt (không lưu mật khẩu dạng chữ thường trong database).
 */
@Configuration
public class MatKhauConfig_24133026 {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
