package khachhang;

import java.util.ArrayList;

import tam.MaHoa;

public class khachhangbo {

    khachhangdao khdao = new khachhangdao();
    MaHoa mh = new MaHoa();

    // Tham số pass là MẬT KHẨU GỐC - việc mã hóa do lớp này thực hiện.
    // Trả về: 1 = thành công, -1 = trùng tên đăng nhập
    public int Them(Long makh, String hoten, String diachi,
                    String sodt, String email, String tendn, String pass)
                    throws Exception {

        if (hoten == null || hoten.trim().isEmpty()
                || tendn == null || tendn.trim().isEmpty()
                || pass == null || pass.isEmpty()) {
            throw new IllegalArgumentException("Vui lòng nhập đầy đủ họ tên, tên đăng nhập và mật khẩu!");
        }

        if (hoten.trim().length() > 50 || tendn.trim().length() > 50
                || (diachi != null && diachi.trim().length() > 50)
                || (sodt != null && sodt.trim().length() > 50)
                || (email != null && email.trim().length() > 50)) {
            throw new IllegalArgumentException("Các trường thông tin tối đa 50 ký tự!");
        }

        return khdao.Them(makh,
                hoten.trim(),
                diachi == null ? null : diachi.trim(),
                sodt == null ? null : sodt.trim(),
                email == null ? null : email.trim(),
                tendn.trim(),
                mh.ecrypt(pass));
    }

    // Tham số pass là MẬT KHẨU GỐC người dùng nhập.
    // Trả về khachhang (đã xóa pass khỏi đối tượng) nếu đúng, null nếu sai.
    public khachhang KtDangNhap(String tendn, String pass) throws Exception {

        if (tendn == null || tendn.trim().isEmpty() || pass == null || pass.isEmpty()) {
            return null;
        }

        khachhang kh = khdao.getTheoTenDN(tendn.trim());

        if (kh == null || !mh.khop(pass, kh.getPass())) {
            return null;
        }

        // Tài khoản cũ còn lưu mật khẩu thô -> tự động nâng cấp sang dạng mã hóa
        if (!mh.laDaMaHoa(kh.getPass())) {
            try {
                khdao.CapNhatMatKhau(kh.getMakh().longValue(), mh.ecrypt(pass));
            } catch (Exception e) {
                e.printStackTrace(); // không chặn đăng nhập nếu nâng cấp thất bại
            }
        }

        kh.setPass(null); // không giữ mật khẩu trong Session
        return kh;
    }

    public khachhang getTheoTenDN(String tendn) throws Exception {
        return khdao.getTheoTenDN(tendn);
    }

    public ArrayList<khachhang> getDanhSach(String key) throws Exception {
        return khdao.getDanhSach(key);
    }
}
