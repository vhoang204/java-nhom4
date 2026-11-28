package sach;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;

import ketnoi.ketnoisql;
import loai.loai;
import loai.loaidao;

public class sachdao {

    private static final String SQL_CHON =
        "SELECT masach, tensach, soluong, gia, maloai, sotap, anh, NgayNhap, tacgia FROM sach ";

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    // Đọc 1 dòng ResultSet thành đối tượng sach (anh có thể null)
    private sach doc(ResultSet rs) throws SQLException {
        Timestamp tg = rs.getTimestamp("NgayNhap");
        return new sach(
            rs.getString("masach"),
            nz(rs.getString("tensach")),
            nz(rs.getString("tacgia")),
            rs.getLong("gia"),
            rs.getLong("soluong"),
            rs.getString("anh"),
            nz(rs.getString("maloai")),
            rs.getString("sotap"),
            tg == null ? null : new java.util.Date(tg.getTime())
        );
    }

    // Lấy toàn bộ sách (mới nhập xếp trước)
    public ArrayList<sach> getSach() throws Exception {
        ArrayList<sach> ds = new ArrayList<sach>();
        String sql = SQL_CHON + "ORDER BY NgayNhap DESC, masach";

        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql);
             ResultSet rs = cmd.executeQuery()) {

            while (rs.next()) {
                ds.add(doc(rs));
            }
        }
        return ds;
    }

    // Lọc theo mã loại
    public ArrayList<sach> getSachTheoLoai(String maloai) throws Exception {
        ArrayList<sach> ds = new ArrayList<sach>();
        String sql = SQL_CHON + "WHERE maloai = ? ORDER BY NgayNhap DESC, masach";

        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql)) {

            cmd.setString(1, maloai);
            try (ResultSet rs = cmd.executeQuery()) {
                while (rs.next()) {
                    ds.add(doc(rs));
                }
            }
        }
        return ds;
    }

    // Tìm theo tên sách hoặc tác giả
    public ArrayList<sach> timSach(String key) throws Exception {
        ArrayList<sach> ds = new ArrayList<sach>();
        String sql = SQL_CHON
                   + "WHERE tensach LIKE ? ESCAPE '\\' OR tacgia LIKE ? ESCAPE '\\' "
                   + "ORDER BY NgayNhap DESC, masach";

        String mau = "%" + escapeLike(key) + "%";

        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql)) {

            cmd.setString(1, mau);
            cmd.setString(2, mau);
            try (ResultSet rs = cmd.executeQuery()) {
                while (rs.next()) {
                    ds.add(doc(rs));
                }
            }
        }
        return ds;
    }

    // Lấy 1 sách theo mã (null nếu không có)
    public sach getSachTheoMa(String masach) throws Exception {
        String sql = SQL_CHON + "WHERE masach = ?";

        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql)) {

            cmd.setString(1, masach);
            try (ResultSet rs = cmd.executeQuery()) {
                if (rs.next()) {
                    return doc(rs);
                }
            }
        }
        return null;
    }

    // Thêm sách. Trả về: 1 = thành công, -1 = trùng mã sách
    public int Them(sach s) throws Exception {
        try (Connection cn = ketnoisql.getConnection()) {

            try (PreparedStatement kt = cn.prepareStatement(
                    "SELECT COUNT(*) FROM sach WHERE masach = ?")) {
                kt.setString(1, s.getMasach());
                try (ResultSet rs = kt.executeQuery()) {
                    if (rs.next() && rs.getInt(1) > 0) {
                        return -1;
                    }
                }
            }

            String sql = "INSERT INTO sach (masach, tensach, soluong, gia, maloai, sotap, anh, NgayNhap, tacgia) "
                       + "VALUES (?, ?, ?, ?, ?, ?, ?, GETDATE(), ?)";

            try (PreparedStatement cmd = cn.prepareStatement(sql)) {
                cmd.setString(1, s.getMasach());
                cmd.setString(2, s.getTensach());
                cmd.setLong(3, s.getSoluong() == null ? 0L : s.getSoluong());
                cmd.setLong(4, s.getGia() == null ? 0L : s.getGia());
                cmd.setString(5, s.getMaloai());
                cmd.setString(6, s.getSotap());
                cmd.setString(7, s.getAnh());
                cmd.setString(8, s.getTacgia());
                return cmd.executeUpdate();
            }
        }
    }

    // Sửa sách theo mã. Nếu anh == null thì giữ nguyên ảnh cũ trong DB
    public int Sua(sach s) throws Exception {
        String sql = "UPDATE sach SET tensach = ?, soluong = ?, gia = ?, maloai = ?, "
                   + "sotap = ?, anh = ISNULL(?, anh), tacgia = ? WHERE masach = ?";

        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql)) {

            cmd.setString(1, s.getTensach());
            cmd.setLong(2, s.getSoluong() == null ? 0L : s.getSoluong());
            cmd.setLong(3, s.getGia() == null ? 0L : s.getGia());
            cmd.setString(4, s.getMaloai());
            cmd.setString(5, s.getSotap());
            cmd.setString(6, s.getAnh());
            cmd.setString(7, s.getTacgia());
            cmd.setString(8, s.getMasach());
            return cmd.executeUpdate();
        }
    }

    // Xóa sách. Trả về: 1 = thành công, 0 = không tìm thấy, -1 = sách đã nằm trong hóa đơn (không cho xóa)
    // Lưu ý: FK ChiTietHoaDon -> sach là ON DELETE CASCADE nên nếu xóa sẽ mất cả lịch sử mua hàng.
    public int Xoa(String masach) throws Exception {
        try (Connection cn = ketnoisql.getConnection()) {

            try (PreparedStatement kt = cn.prepareStatement(
                    "SELECT COUNT(*) FROM ChiTietHoaDon WHERE MaSach = ?")) {
                kt.setString(1, masach);
                try (ResultSet rs = kt.executeQuery()) {
                    if (rs.next() && rs.getInt(1) > 0) {
                        return -1;
                    }
                }
            }

            try (PreparedStatement cmd = cn.prepareStatement(
                    "DELETE FROM sach WHERE masach = ?")) {
                cmd.setString(1, masach);
                return cmd.executeUpdate();
            }
        }
    }

    // Giữ lại hàm cũ để code cũ không bị lỗi
    public ArrayList<loai> getLoai() throws Exception {
        return new loaidao().getloai();
    }

    // Thoát ký tự đặc biệt của LIKE (dùng với ESCAPE '\')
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