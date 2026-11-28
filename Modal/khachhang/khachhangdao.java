package khachhang;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import ketnoi.ketnoisql;

public class khachhangdao {

    // Thêm khách hàng (makh == null -> tự sinh = MAX + 1).
    // Trả về: 1 = thành công, -1 = trùng tên đăng nhập
    public int Them(Long makh, String hoten, String diachi,
                    String sodt, String email, String tendn,
                    String pass) throws Exception {

        Connection cn = ketnoisql.getConnection();

        try {
            cn.setAutoCommit(false);

            // Khóa bảng để kiểm tra trùng + sinh mã an toàn khi nhiều người đăng ký cùng lúc
            try (PreparedStatement kt = cn.prepareStatement(
                    "SELECT COUNT(*) FROM KhachHang WITH (TABLOCKX, HOLDLOCK) WHERE tendn = ?")) {
                kt.setString(1, tendn);
                try (ResultSet rs = kt.executeQuery()) {
                    if (rs.next() && rs.getInt(1) > 0) {
                        cn.rollback();
                        return -1;
                    }
                }
            }

            long maMoi;

            if (makh == null) {
                maMoi = 1;
                try (PreparedStatement cmdMa = cn.prepareStatement(
                        "SELECT ISNULL(MAX(makh), 0) + 1 FROM KhachHang");
                     ResultSet rsMa = cmdMa.executeQuery()) {
                    if (rsMa.next()) {
                        maMoi = rsMa.getLong(1);
                    }
                }
            } else {
                maMoi = makh.longValue();
            }

            String sql = "INSERT INTO KhachHang (makh, hoten, diachi, sodt, email, tendn, pass) "
                       + "VALUES (?, ?, ?, ?, ?, ?, ?)";

            int kq;
            try (PreparedStatement cmd = cn.prepareStatement(sql)) {
                cmd.setLong(1, maMoi);
                cmd.setString(2, hoten);
                cmd.setString(3, diachi);
                cmd.setString(4, sodt);
                cmd.setString(5, email);
                cmd.setString(6, tendn);
                cmd.setString(7, pass);
                kq = cmd.executeUpdate();
            }

            cn.commit();
            return kq;

        } catch (Exception e) {
            try { cn.rollback(); } catch (Exception ignore) { }
            throw e;
        } finally {
            cn.close();
        }
    }

    // Lấy khách hàng theo tên đăng nhập (có kèm pass đang lưu để BO so khớp)
    public khachhang getTheoTenDN(String tendn) throws Exception {
        String sql = "SELECT makh, hoten, diachi, sodt, email, tendn, pass "
                   + "FROM KhachHang WHERE tendn = ?";

        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql)) {

            cmd.setString(1, tendn);

            try (ResultSet rs = cmd.executeQuery()) {
                if (rs.next()) {
                    return new khachhang(
                        rs.getLong("makh"),
                        rs.getString("hoten"),
                        rs.getString("diachi"),
                        rs.getString("sodt"),
                        rs.getString("email"),
                        rs.getString("tendn"),
                        rs.getString("pass"));
                }
            }
        }
        return null;
    }

    // Lấy danh sách khách hàng kèm số đơn đã đặt (dùng cho Admin)
    public ArrayList<khachhang> getDanhSach(String key) throws Exception {
        ArrayList<khachhang> ds = new ArrayList<khachhang>();
        boolean coTuKhoa = key != null && !key.trim().isEmpty();

        String sql = "SELECT k.makh, k.hoten, k.diachi, k.sodt, k.email, k.tendn, "
                   + "       COUNT(h.MaHoaDon) AS sodon "
                   + "FROM KhachHang k "
                   + "LEFT JOIN hoadon h ON k.makh = h.makh ";
        if (coTuKhoa) {
            sql += "WHERE k.hoten LIKE ? ESCAPE '\\' "
                 + "   OR k.tendn LIKE ? ESCAPE '\\' "
                 + "   OR k.email LIKE ? ESCAPE '\\' "
                 + "   OR k.sodt LIKE ? ESCAPE '\\' ";
        }
        sql += "GROUP BY k.makh, k.hoten, k.diachi, k.sodt, k.email, k.tendn "
             + "ORDER BY k.makh DESC";

        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql)) {
            if (coTuKhoa) {
                String mau = "%" + escapeLike(key) + "%";
                cmd.setString(1, mau);
                cmd.setString(2, mau);
                cmd.setString(3, mau);
                cmd.setString(4, mau);
            }
            try (ResultSet rs = cmd.executeQuery()) {
                while (rs.next()) {
                    ds.add(new khachhang(
                        rs.getLong("makh"),
                        rs.getString("hoten"),
                        rs.getString("diachi"),
                        rs.getString("sodt"),
                        rs.getString("email"),
                        rs.getString("tendn"),
                        null,
                        rs.getInt("sodon")));
                }
            }
        }
        return ds;
    }

    // Cập nhật mật khẩu (dùng khi nâng cấp mật khẩu cũ sang dạng mã hóa)
    public int CapNhatMatKhau(long makh, String passMoi) throws Exception {
        String sql = "UPDATE KhachHang SET pass = ? WHERE makh = ?";

        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql)) {

            cmd.setString(1, passMoi);
            cmd.setLong(2, makh);
            return cmd.executeUpdate();
        }
    }

    private static String escapeLike(String s) {
        if (s == null) {
            return "";
        }
        return s.trim()
                .replace("\\", "\\\\")
                .replace("%", "\\%")
                .replace("_", "\\_")
                .replace("[", "\\[");
    }
}
