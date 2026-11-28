package thongke;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import ketnoi.ketnoisql;

public class thongkedao {

    public long getTongDoanhThu() throws Exception {
        String sql = "SELECT ISNULL(SUM(CAST(c.SoLuongMua AS BIGINT) * ISNULL(s.gia, 0)), 0) "
                   + "FROM hoadon h "
                   + "INNER JOIN ChiTietHoaDon c ON h.MaHoaDon = c.MaHoaDon "
                   + "INNER JOIN sach s ON c.MaSach = s.masach "
                   + "WHERE h.damua = 1";
        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql);
             ResultSet rs = cmd.executeQuery()) {
            if (rs.next()) {
                return rs.getLong(1);
            }
        }
        return 0L;
    }

    public long getTongDonHang() throws Exception {
        String sql = "SELECT COUNT(*) FROM hoadon";
        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql);
             ResultSet rs = cmd.executeQuery()) {
            if (rs.next()) {
                return rs.getLong(1);
            }
        }
        return 0L;
    }

    public long getTongDonHangDaMua() throws Exception {
        String sql = "SELECT COUNT(*) FROM hoadon WHERE damua = 1";
        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql);
             ResultSet rs = cmd.executeQuery()) {
            if (rs.next()) {
                return rs.getLong(1);
            }
        }
        return 0L;
    }

    public long getTongSachDaBan() throws Exception {
        String sql = "SELECT ISNULL(SUM(CAST(SoLuongMua AS BIGINT)), 0) FROM ChiTietHoaDon";
        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql);
             ResultSet rs = cmd.executeQuery()) {
            if (rs.next()) {
                return rs.getLong(1);
            }
        }
        return 0L;
    }

    public long getTongKhachHang() throws Exception {
        String sql = "SELECT COUNT(*) FROM KhachHang";
        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql);
             ResultSet rs = cmd.executeQuery()) {
            if (rs.next()) {
                return rs.getLong(1);
            }
        }
        return 0L;
    }

    public ArrayList<Integer> getDanhSachNam() throws Exception {
        ArrayList<Integer> ds = new ArrayList<Integer>();
        String sql = "SELECT DISTINCT YEAR(NgayMua) AS nam FROM hoadon WHERE NgayMua IS NOT NULL ORDER BY nam DESC";
        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql);
             ResultSet rs = cmd.executeQuery()) {
            while (rs.next()) {
                ds.add(rs.getInt("nam"));
            }
        }
        return ds;
    }

    // Doanh thu theo 12 tháng (nam == null -> tổng hợp tất cả các năm có hóa đơn đã thanh toán)
    public ArrayList<doanhthuthang> getDoanhThuTheoThang(Integer nam) throws Exception {
        long[] doanhThuThang = new long[13];
        int[] soDonThang = new int[13];

        String sql = "SELECT MONTH(h.NgayMua) AS thang, "
                   + "       COUNT(DISTINCT h.MaHoaDon) AS sodon, "
                   + "       ISNULL(SUM(CAST(c.SoLuongMua AS BIGINT) * ISNULL(s.gia, 0)), 0) AS doanhthu "
                   + "FROM hoadon h "
                   + "INNER JOIN ChiTietHoaDon c ON h.MaHoaDon = c.MaHoaDon "
                   + "INNER JOIN sach s ON c.MaSach = s.masach "
                   + "WHERE h.damua = 1 ";
        if (nam != null) {
            sql += "AND YEAR(h.NgayMua) = ? ";
        }
        sql += "GROUP BY MONTH(h.NgayMua)";

        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql)) {
            if (nam != null) {
                cmd.setInt(1, nam.intValue());
            }
            try (ResultSet rs = cmd.executeQuery()) {
                while (rs.next()) {
                    int thang = rs.getInt("thang");
                    if (thang >= 1 && thang <= 12) {
                        soDonThang[thang] = rs.getInt("sodon");
                        doanhThuThang[thang] = rs.getLong("doanhthu");
                    }
                }
            }
        }

        ArrayList<doanhthuthang> ds = new ArrayList<doanhthuthang>();
        for (int t = 1; t <= 12; t++) {
            ds.add(new doanhthuthang(t, soDonThang[t], doanhThuThang[t]));
        }
        return ds;
    }

    public ArrayList<doanhthungay> getDoanhThuTheoNgay(Integer nam) throws Exception {
        ArrayList<doanhthungay> ds = new ArrayList<doanhthungay>();
        String sql = "SELECT CAST(h.NgayMua AS DATE) AS ngay, "
                   + "       COUNT(DISTINCT h.MaHoaDon) AS sodon, "
                   + "       ISNULL(SUM(CAST(c.SoLuongMua AS BIGINT) * ISNULL(s.gia, 0)), 0) AS doanhthu "
                   + "FROM hoadon h "
                   + "INNER JOIN ChiTietHoaDon c ON h.MaHoaDon = c.MaHoaDon "
                   + "INNER JOIN sach s ON c.MaSach = s.masach "
                   + "WHERE h.damua = 1 ";
        if (nam != null) {
            sql += "AND YEAR(h.NgayMua) = ? ";
        }
        sql += "GROUP BY CAST(h.NgayMua AS DATE) "
             + "ORDER BY CAST(h.NgayMua AS DATE) DESC";

        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql)) {
            if (nam != null) {
                cmd.setInt(1, nam.intValue());
            }
            try (ResultSet rs = cmd.executeQuery()) {
                while (rs.next()) {
                    Date d = rs.getDate("ngay");
                    ds.add(new doanhthungay(
                            d == null ? null : new java.util.Date(d.getTime()),
                            rs.getInt("sodon"),
                            rs.getLong("doanhthu")));
                }
            }
        }
        return ds;
    }

    public ArrayList<danhmucthongke> getThongKeDanhMuc() throws Exception {
        ArrayList<danhmucthongke> ds = new ArrayList<danhmucthongke>();
        String sql = "SELECT l.maloai, l.tenloai, "
                   + "       COUNT(s.masach) AS sodausach, "
                   + "       ISNULL(SUM(ISNULL(s.soluong, 0)), 0) AS tongtonkho "
                   + "FROM loai l "
                   + "LEFT JOIN sach s ON l.maloai = s.maloai "
                   + "GROUP BY l.maloai, l.tenloai "
                   + "ORDER BY COUNT(s.masach) DESC, l.tenloai";

        int tongDauSach = 0;
        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql);
             ResultSet rs = cmd.executeQuery()) {
            while (rs.next()) {
                int soDauSach = rs.getInt("sodausach");
                tongDauSach += soDauSach;
                String tenLoai = rs.getString("tenloai");
                String maLoai = rs.getString("maloai");
                ds.add(new danhmucthongke(
                        maLoai,
                        tenLoai == null || tenLoai.trim().isEmpty() ? maLoai : tenLoai,
                        soDauSach,
                        rs.getLong("tongtonkho"),
                        0.0));
            }
        }

        if (tongDauSach > 0) {
            for (danhmucthongke item : ds) {
                double pct = (item.getSoDauSach() * 100.0) / tongDauSach;
                item.setPhanTram(Math.round(pct * 10.0) / 10.0);
            }
        }
        return ds;
    }

    public ArrayList<sachbanchay> getTopSachBanChay(int limit) throws Exception {
        ArrayList<sachbanchay> ds = new ArrayList<sachbanchay>();
        int topN = limit <= 0 ? 10 : limit;
        String sql = "SELECT TOP " + topN + " s.masach, s.tensach, s.tacgia, l.tenloai, "
                   + "       ISNULL(SUM(CAST(c.SoLuongMua AS BIGINT)), 0) AS soluongban, "
                   + "       ISNULL(SUM(CAST(c.SoLuongMua AS BIGINT) * ISNULL(s.gia, 0)), 0) AS doanhthu "
                   + "FROM ChiTietHoaDon c "
                   + "INNER JOIN sach s ON c.MaSach = s.masach "
                   + "LEFT JOIN loai l ON s.maloai = l.maloai "
                   + "GROUP BY s.masach, s.tensach, s.tacgia, l.tenloai "
                   + "ORDER BY soluongban DESC, doanhthu DESC";

        try (Connection cn = ketnoisql.getConnection();
             PreparedStatement cmd = cn.prepareStatement(sql);
             ResultSet rs = cmd.executeQuery()) {
            while (rs.next()) {
                ds.add(new sachbanchay(
                        rs.getString("masach"),
                        rs.getString("tensach"),
                        rs.getString("tacgia"),
                        rs.getString("tenloai"),
                        rs.getLong("soluongban"),
                        rs.getLong("doanhthu")));
            }
        }
        return ds;
    }
}
