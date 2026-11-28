package loai;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import ketnoi.ketnoisql;

public class loaidao {

    // Lấy toàn bộ loại sách
    public ArrayList<loai> getloai() throws Exception {
        ArrayList<loai> ds = new ArrayList<loai>();
        String sql = "SELECT maloai, tenloai FROM loai ORDER BY tenloai";

        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql);
             ResultSet rs = cmd.executeQuery()) {

            while (rs.next()) {
                ds.add(new loai(rs.getString("maloai"), rs.getString("tenloai")));
            }
        }
        return ds;
    }

    // Lấy 1 loại theo mã (null nếu không có)
    public loai getTheoMa(String maloai) throws Exception {
        String sql = "SELECT maloai, tenloai FROM loai WHERE maloai = ?";

        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql)) {

            cmd.setString(1, maloai);
            try (ResultSet rs = cmd.executeQuery()) {
                if (rs.next()) {
                    return new loai(rs.getString("maloai"), rs.getString("tenloai"));
                }
            }
        }
        return null;
    }

    // Thêm loại. Trả về: 1 = thành công, -1 = trùng mã loại
    public int Them(String maloai, String tenloai) throws Exception {
        try (Connection cn = ketnoisql.getConnection()) {

            try (PreparedStatement kt = cn.prepareStatement(
                    "SELECT COUNT(*) FROM loai WHERE maloai = ?")) {
                kt.setString(1, maloai);
                try (ResultSet rs = kt.executeQuery()) {
                    if (rs.next() && rs.getInt(1) > 0) {
                        return -1;
                    }
                }
            }

            try (PreparedStatement cmd = cn.prepareStatement(
                    "INSERT INTO loai (maloai, tenloai) VALUES (?, ?)")) {
                cmd.setString(1, maloai);
                cmd.setString(2, tenloai);
                return cmd.executeUpdate();
            }
        }
    }

    // Sửa tên loại (mã loại là khóa chính nên không sửa). Trả về số dòng cập nhật
    public int Sua(String maloai, String tenloai) throws Exception {
        String sql = "UPDATE loai SET tenloai = ? WHERE maloai = ?";

        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql)) {

            cmd.setString(1, tenloai);
            cmd.setString(2, maloai);
            return cmd.executeUpdate();
        }
    }

    // Xóa loại. Trả về: 1 = thành công, 0 = không tìm thấy, -1 = loại còn sách (không cho xóa)
    // Lưu ý: FK trong DB là ON DELETE CASCADE nên nếu xóa loại sẽ xóa luôn sách và chi tiết hóa đơn.
    public int Xoa(String maloai) throws Exception {
        try (Connection cn = ketnoisql.getConnection()) {

            try (PreparedStatement kt = cn.prepareStatement(
                    "SELECT COUNT(*) FROM sach WHERE maloai = ?")) {
                kt.setString(1, maloai);
                try (ResultSet rs = kt.executeQuery()) {
                    if (rs.next() && rs.getInt(1) > 0) {
                        return -1;
                    }
                }
            }

            try (PreparedStatement cmd = cn.prepareStatement(
                    "DELETE FROM loai WHERE maloai = ?")) {
                cmd.setString(1, maloai);
                return cmd.executeUpdate();
            }
        }
    }
}