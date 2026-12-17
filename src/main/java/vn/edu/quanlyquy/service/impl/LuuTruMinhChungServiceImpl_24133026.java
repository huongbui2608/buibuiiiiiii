package vn.edu.quanlyquy.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import vn.edu.quanlyquy.exception.MinhChungKhongHopLeException_24133026;
import vn.edu.quanlyquy.service.LuuTruMinhChungService_24133026;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

@Service
public class LuuTruMinhChungServiceImpl_24133026 implements LuuTruMinhChungService_24133026 {

    private static final Set<String> DUOI_FILE_HOP_LE = Set.of("png", "jpg", "jpeg", "gif", "webp");

    private final Path thuMuc;

    public LuuTruMinhChungServiceImpl_24133026(@Value("${app.minhchung.thu-muc}") String thuMucMinhChung) {
        this.thuMuc = Paths.get(thuMucMinhChung).toAbsolutePath().normalize();
        try {
            Files.createDirectories(this.thuMuc);
        } catch (IOException e) {
            throw new UncheckedIOException("Không tạo được thư mục minh chứng " + this.thuMuc, e);
        }
    }

    @Override
    public String luu(MultipartFile hinh) {
        if (hinh == null || hinh.isEmpty()) {
            throw new MinhChungKhongHopLeException_24133026("Vui lòng chọn file hình minh chứng.");
        }
        String duoiFile = StringUtils.getFilenameExtension(hinh.getOriginalFilename());
        duoiFile = duoiFile == null ? "" : duoiFile.toLowerCase(Locale.ROOT);
        if (!DUOI_FILE_HOP_LE.contains(duoiFile)) {
            throw new MinhChungKhongHopLeException_24133026("Chỉ nhận hình .png, .jpg, .jpeg, .gif hoặc .webp.");
        }
        if (!laFileHinh(hinh)) {
            throw new MinhChungKhongHopLeException_24133026("Nội dung file không phải là hình ảnh.");
        }

        // Tên file do server tự đặt: không trùng và không chứa đường dẫn lạ (../) từ phía người dùng.
        String tenFile = "mc-" + UUID.randomUUID() + "." + duoiFile;
        Path dich = thuMuc.resolve(tenFile).normalize();
        try (InputStream in = hinh.getInputStream()) {
            Files.copy(in, dich, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new UncheckedIOException("Không lưu được hình minh chứng", e);
        }
        return tenFile;
    }

    @Override
    public void xoa(String tenFile) {
        if (!StringUtils.hasText(tenFile)) {
            return;
        }
        Path file = thuMuc.resolve(tenFile).normalize();
        if (!thuMuc.equals(file.getParent())) {
            return;
        }
        try {
            Files.deleteIfExists(file);
        } catch (IOException ignored) {
            // Không xóa được file cũ thì bỏ qua, không ảnh hưởng nghiệp vụ.
        }
    }

    @Override
    public Path thuMucMinhChung() {
        return thuMuc;
    }

    /** Kiểm tra chữ ký đầu file (magic bytes) của PNG, JPEG, GIF, WEBP. */
    private boolean laFileHinh(MultipartFile hinh) {
        byte[] dau = new byte[12];
        int doc;
        try (InputStream in = hinh.getInputStream()) {
            doc = in.readNBytes(dau, 0, dau.length);
        } catch (IOException e) {
            return false;
        }
        if (doc >= 8 && (dau[0] & 0xFF) == 0x89 && dau[1] == 'P' && dau[2] == 'N' && dau[3] == 'G') {
            return true;
        }
        if (doc >= 3 && (dau[0] & 0xFF) == 0xFF && (dau[1] & 0xFF) == 0xD8 && (dau[2] & 0xFF) == 0xFF) {
            return true;
        }
        if (doc >= 6 && dau[0] == 'G' && dau[1] == 'I' && dau[2] == 'F' && dau[3] == '8') {
            return true;
        }
        return doc >= 12 && dau[0] == 'R' && dau[1] == 'I' && dau[2] == 'F' && dau[3] == 'F'
                && dau[8] == 'W' && dau[9] == 'E' && dau[10] == 'B' && dau[11] == 'P';
    }
}
