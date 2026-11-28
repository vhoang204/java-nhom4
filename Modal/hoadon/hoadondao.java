package hoadon;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.LinkedHashMap;

import giohang.giohang;
import ketnoi.ketnoisql;

public class hoadondao {

    private static final String SQL_CHON =
        "SELECT h.MaHoaDon, h.makh, h.NgayMua, h.damua, k.hoten, "
      + "       c.MaChiTietHD, c.MaSach, s.tensach, s.gia, c.SoLuongMua "
      + "FROM hoadon h "
      + "LEFT JOIN KhachHang k ON k.makh = h.makh "
      + "LEFT JOIN ChiTietHoaDon c ON c.MaHoaDon = h.MaHoaDon "
      + "LEFT JOIN sach s ON s.masach = c.MaSach ";

    private static final String SQL_SAPXEP =
        "ORDER BY h.NgayMua DESC, h.MaHoaDon DESC, c.MaChiTietHD";

    private boolean isIdentityColumn(Connection cn, String tableName, String columnName) throws Exception {
        String sql = "SELECT COLUMNPROPERTY(OBJECT_ID(?), ?, 'IsIdentity')";
        try (PreparedStatement cmd = cn.prepareStatement(sql)) {
            cmd.setString(1, tableName);
            cmd.setString(2, columnName);
            try (ResultSet rs = cmd.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) == 1;
                }
            }
        }
        return false;
    }

    // Tạo hóa đơn + chi tiết + trừ tồn kho trong 1 transaction. Trả về mã hóa đơn mới.
    // Hỗ trợ cả bảng bật IDENTITY (RETURN_GENERATED_KEYS) lẫn bảng không bật IDENTITY (theo script QlSach).
    public long ThemHoaDon(long makh, ArrayList<giohang> ds) throws Exception {

        if (ds == null || ds.isEmpty()) {
            throw new IllegalArgumentException("Giỏ hàng đang trống!");
        }

        Connection cn = ketnoisql.getConnection();

        try {
            cn.setAutoCommit(false);

            boolean hdIdentity = isIdentityColumn(cn, "dbo.hoadon", "MaHoaDon");
            boolean ctIdentity = isIdentityColumn(cn, "dbo.ChiTietHoaDon", "MaChiTietHD");

            // 1. Tạo hóa đơn (mặc định chưa thanh toán: damua = 0)
            long maHD = 0;
            if (hdIdentity) {
                try (PreparedStatement c = cn.prepareStatement(
                        "INSERT INTO hoadon (makh, NgayMua, damua) VALUES (?, GETDATE(), 0)",
                        Statement.RETURN_GENERATED_KEYS)) {
                    c.setLong(1, makh);
                    c.executeUpdate();
                    try (ResultSet rs = c.getGeneratedKeys()) {
                        if (rs.next()) {
                            maHD = rs.getLong(1);
                        } else {
                            throw new IllegalStateException("Không lấy được mã hóa đơn vừa tạo!");
                        }
                    }
                }
            } else {
                maHD = 1;
                try (PreparedStatement c = cn.prepareStatement(
                        "SELECT ISNULL(MAX(MaHoaDon), 0) + 1 FROM hoadon WITH (TABLOCKX, HOLDLOCK)");
                     ResultSet rs = c.executeQuery()) {
                    if (rs.next()) {
                        maHD = rs.getLong(1);
                    }
                }
                try (PreparedStatement c = cn.prepareStatement(
                        "INSERT INTO hoadon (MaHoaDon, makh, NgayMua, damua) VALUES (?, ?, GETDATE(), 0)")) {
                    c.setLong(1, maHD);
                    c.setLong(2, makh);
                    c.executeUpdate();
                }
            }

            // 2. Thêm từng chi tiết và trừ tồn kho
            long maCT = 0;
            if (!ctIdentity) {
                try (PreparedStatement c = cn.prepareStatement(
                        "SELECT ISNULL(MAX(MaChiTietHD), 0) FROM ChiTietHoaDon WITH (TABLOCKX, HOLDLOCK)");
                     ResultSet rs = c.executeQuery()) {
                    if (rs.next()) {
                        maCT = rs.getLong(1);
                    }
                }
            }

            String sqlThemCT = ctIdentity
                    ? "INSERT INTO ChiTietHoaDon (MaSach, SoLuongMua, MaHoaDon) VALUES (?, ?, ?)"
                    : "INSERT INTO ChiTietHoaDon (MaChiTietHD, MaSach, SoLuongMua, MaHoaDon) VALUES (?, ?, ?, ?)";

            try (PreparedStatement truKho = cn.prepareStatement(
                    "UPDATE sach SET soluong = soluong - ? WHERE masach = ? AND ISNULL(soluong, 0) >= ?");
                 PreparedStatement themCT = cn.prepareStatement(sqlThemCT)) {

                for (giohang h : ds) {
                    if (h == null || h.getMahang() == null || h.getMahang().trim().isEmpty()) {
                        continue;
                    }

                    long sl = h.getSoluong() == null ? 0L : h.getSoluong();
                    String tenSach = h.getTenhang() == null ? h.getMahang() : h.getTenhang();

                    if (sl <= 0 || sl > Integer.MAX_VALUE) {
                        throw new IllegalArgumentException(
                            "Số lượng sách \"" + tenSach + "\" không hợp lệ!");
                    }

                    truKho.setLong(1, sl);
                    truKho.setString(2, h.getMahang());
                    truKho.setLong(3, sl);

                    if (truKho.executeUpdate() == 0) {
                        throw new IllegalStateException(
                            "Sách \"" + tenSach + "\" không đủ số lượng trong kho!");
                    }

                    if (ctIdentity) {
                        themCT.setString(1, h.getMahang());
                        themCT.setInt(2, (int) sl);
                        themCT.setLong(3, maHD);
                    } else {
                        maCT++;
                        themCT.setLong(1, maCT);
                        themCT.setString(2, h.getMahang());
                        themCT.setInt(3, (int) sl);
                        themCT.setLong(4, maHD);
                    }
                    themCT.executeUpdate();
                }
            }

            cn.commit();
            return maHD;

        } catch (Exception e) {
            try {
                cn.rollback();
            } catch (Exception ignore) {
            }
            throw e;
        } finally {
            cn.close();
        }
    }

    // Đọc kết quả JOIN (mỗi dòng = 1 chi tiết) và gom lại thành danh sách hóa đơn
    private ArrayList<hoadon> doc(PreparedStatement cmd) throws Exception {
        LinkedHashMap<Long, hoadon> map = new LinkedHashMap<Long, hoadon>();

        try (ResultSet rs = cmd.executeQuery()) {
            while (rs.next()) {
                long mahd = rs.getLong("MaHoaDon");
                hoadon hd = map.get(mahd);

                if (hd == null) {
                    Timestamp tg = rs.getTimestamp("NgayMua");
                    hd = new hoadon(mahd,
                            rs.getLong("makh"),
                            rs.getString("hoten"),
                            tg == null ? null : new java.util.Date(tg.getTime()),
                            rs.getBoolean("damua"));
                    map.put(mahd, hd);
                }

                String masach = rs.getString("MaSach");
                if (masach != null) {
                    String tenSach = rs.getString("tensach");
                    hd.getDs().add(new chitiethoadon(
                            rs.getLong("MaChiTietHD"),
                            mahd,
                            masach,
                            tenSach == null ? masach : tenSach,
                            rs.getLong("gia"),
                            rs.getLong("SoLuongMua")));
                }
            }
        }
        return new ArrayList<hoadon>(map.values());
    }

    // Lịch sử mua hàng của 1 khách (mới nhất trước)
    public ArrayList<hoadon> getTheoKhachHang(long makh) throws Exception {
        String sql = SQL_CHON + "WHERE h.makh = ? " + SQL_SAPXEP;

        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql)) {
            cmd.setLong(1, makh);
            return doc(cmd);
        }
    }

    // Dùng cho Admin: damua = null (tất cả), TRUE (đã thanh toán), FALSE (chưa thanh toán)
    public ArrayList<hoadon> getTatCa(Boolean damua) throws Exception {
        String where = "";

        if (damua != null) {
            where = damua.booleanValue()
                  ? "WHERE h.damua = 1 "
                  : "WHERE (h.damua = 0 OR h.damua IS NULL) ";
        }

        String sql = SQL_CHON + where + SQL_SAPXEP;

        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql)) {
            return doc(cmd);
        }
    }

    public hoadon getTheoMa(long mahd) throws Exception {
        String sql = SQL_CHON + "WHERE h.MaHoaDon = ? " + SQL_SAPXEP;

        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql)) {
            cmd.setLong(1, mahd);
            ArrayList<hoadon> kq = doc(cmd);
            return kq.isEmpty() ? null : kq.get(0);
        }
    }

    // Admin duyệt: chưa thanh toán -> đã thanh toán. Trả về số dòng cập nhật (0 = không có hoặc đã duyệt rồi)
    public int XacNhan(long mahd) throws Exception {
        String sql = "UPDATE hoadon SET damua = 1 WHERE MaHoaDon = ? AND (damua = 0 OR damua IS NULL)";

        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql)) {
            cmd.setLong(1, mahd);
            return cmd.executeUpdate();
        }
    }
}
