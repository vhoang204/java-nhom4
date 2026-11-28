package hoadon;

import java.util.ArrayList;

import giohang.giohangbo;

public class hoadonbo {

    hoadondao hdao = new hoadondao();

    // Đặt hàng từ giỏ: lưu hoadon + ChiTietHoaDon. Trả về mã hóa đơn mới.
    public long DatHang(long makh, giohangbo gh) throws Exception {
        if (gh == null || gh.rong()) {
            throw new IllegalArgumentException("Giỏ hàng đang trống!");
        }
        return hdao.ThemHoaDon(makh, gh.getDs());
    }

    public ArrayList<hoadon> getTheoKhachHang(long makh) throws Exception {
        return hdao.getTheoKhachHang(makh);
    }

    // null = tất cả, TRUE = đã thanh toán, FALSE = chưa thanh toán
    public ArrayList<hoadon> getTatCa(Boolean damua) throws Exception {
        return hdao.getTatCa(damua);
    }

    public hoadon getTheoMa(long mahd) throws Exception {
        return hdao.getTheoMa(mahd);
    }

    // 1 = đã duyệt, 0 = không tìm thấy hoặc đã được duyệt trước đó
    public int XacNhan(long mahd) throws Exception {
        return hdao.XacNhan(mahd);
    }
}