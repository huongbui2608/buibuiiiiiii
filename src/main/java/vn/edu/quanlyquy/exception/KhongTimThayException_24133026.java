package vn.edu.quanlyquy.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class KhongTimThayException_24133026 extends RuntimeException {

    public KhongTimThayException_24133026(String message) {
        super(message);
    }
}
