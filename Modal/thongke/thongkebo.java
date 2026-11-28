package thongke;

import java.util.ArrayList;

public class thongkebo {

    thongkedao tkdao = new thongkedao();

    public long getTongDoanhThu() throws Exception {
        return tkdao.getTongDoanhThu();
    }

    public long getTongDonHang() throws Exception {
        return tkdao.getTongDonHang();
    }

    public long getTongDonHangDaMua() throws Exception {
        return tkdao.getTongDonHangDaMua();
    }

    public long getTongSachDaBan() throws Exception {
        return tkdao.getTongSachDaBan();
    }

    public long getTongKhachHang() throws Exception {
        return tkdao.getTongKhachHang();
    }

    public ArrayList<Integer> getDanhSachNam() throws Exception {
        return tkdao.getDanhSachNam();
    }

    public ArrayList<doanhthuthang> getDoanhThuTheoThang(Integer nam) throws Exception {
        return tkdao.getDoanhThuTheoThang(nam);
    }

    public ArrayList<doanhthungay> getDoanhThuTheoNgay(Integer nam) throws Exception {
        return tkdao.getDoanhThuTheoNgay(nam);
    }

    public ArrayList<danhmucthongke> getThongKeDanhMuc() throws Exception {
        return tkdao.getThongKeDanhMuc();
    }

    public ArrayList<sachbanchay> getTopSachBanChay(int limit) throws Exception {
        return tkdao.getTopSachBanChay(limit);
    }
}
