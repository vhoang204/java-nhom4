package quantri;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import ketnoi.ketnoisql;

public class quantridao {

    public quantri getTheoTen(String tendangnhap) throws Exception {
        String sql = "SELECT TenDangNhap, MatKhau, Quyen FROM DangNhap WHERE TenDangNhap = ?";

        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql)) {

            cmd.setString(1, tendangnhap);

            try (ResultSet rs = cmd.executeQuery()) {
                if (rs.next()) {
                    return new quantri(
                        rs.getString("TenDangNhap"),
                        rs.getString("MatKhau"),
                        rs.getBoolean("Quyen"));
                }
            }
        }
        return null;
    }

    public int CapNhatMatKhau(String tendangnhap, String matKhauMoi) throws Exception {
        String sql = "UPDATE DangNhap SET MatKhau = ? WHERE TenDangNhap = ?";

        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql)) {

            cmd.setString(1, matKhauMoi);
            cmd.setString(2, tendangnhap);
            return cmd.executeUpdate();
        }
    }
}