package quantri;

import tam.MaHoa;

public class quantribo {

    quantridao qdao = new quantridao();
    MaHoa mh = new MaHoa();

    // pass là mật khẩu gốc. Trả về quantri (đã xóa mật khẩu) nếu đúng, null nếu sai.
    // Controller cần kiểm tra thêm isAdmin() để cho phép vào trang quản trị.
    public quantri KtDangNhap(String tendn, String pass) throws Exception {

        if (tendn == null || tendn.trim().isEmpty() || pass == null || pass.isEmpty()) {
            return null;
        }

        quantri q = qdao.getTheoTen(tendn.trim());

        if (q == null || !mh.khop(pass, q.getMatkhau())) {
            return null;
        }

        // Mật khẩu cũ dạng thô -> nâng cấp sang dạng mã hóa
        if (!mh.laDaMaHoa(q.getMatkhau())) {
            try {
                qdao.CapNhatMatKhau(q.getTendangnhap(), mh.ecrypt(pass));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        q.setMatkhau(null);
        return q;
    }
}