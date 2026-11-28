package tam;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Base64;

/**
 * Mã hóa mật khẩu: SHA-256 -> Base64 (44 ký tự, vừa cột nvarchar(50)).
 * Tương thích ngược: dữ liệu cũ lưu mật khẩu thô (vd. "123") vẫn đăng nhập được
 * và sẽ được tự động nâng cấp lên dạng mã hóa ở lần đăng nhập đầu tiên.
 */
public class MaHoa {

    private static final Charset UTF8 = Charset.forName("UTF-8");

    // Giữ nguyên tên hàm cũ (ecrypt) để không phải sửa nơi gọi
    public String ecrypt(String text) {
        if (text == null) {
            return null;
        }
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] kq = md.digest(text.getBytes(UTF8));
            return Base64.getEncoder().encodeToString(kq);
        } catch (Exception e) {
            throw new RuntimeException("Không thể mã hóa mật khẩu", e);
        }
    }

    // Chuỗi trong DB có đúng dạng SHA-256 Base64 do ecrypt() tạo ra hay không
    public boolean laDaMaHoa(String stored) {
        return stored != null
            && stored.length() == 44
            && stored.endsWith("=")
            && stored.matches("[A-Za-z0-9+/]{43}=");
    }

    // So khớp mật khẩu nhập vào với giá trị đang lưu trong DB
    public boolean khop(String matKhauNhap, String stored) {
        if (matKhauNhap == null || stored == null) {
            return false;
        }
        if (laDaMaHoa(stored)) {
            return stored.equals(ecrypt(matKhauNhap));
        }
        // Dữ liệu cũ: mật khẩu thô
        return stored.equals(matKhauNhap);
    }
}