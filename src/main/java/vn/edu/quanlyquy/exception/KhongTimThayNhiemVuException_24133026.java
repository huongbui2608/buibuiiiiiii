package vn.edu.quanlyquy.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class KhongTimThayNhiemVuException_24133026 extends RuntimeException {

    public KhongTimThayNhiemVuException_24133026(Long id) {
        super("Không tìm thấy nhiệm vụ có mã " + id);
    }
}
