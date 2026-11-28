package giohang;

import java.util.ArrayList;

public class giohangbo {

    public ArrayList<giohang> ds = new ArrayList<giohang>();

    private giohang tim(String mahang) {
        if (mahang == null) {
            return null;
        }
        String target = mahang.trim();
        for (giohang h : ds) {
            if (h != null && h.getMahang() != null && h.getMahang().equals(target)) {
                return h;
            }
        }
        return null;
    }

    // Thêm sách vào giỏ; trùng mã thì cộng dồn số lượng
    public void Them(String mahang, String tenhang, Long gia, Long soluong)
            throws Exception {

        if (mahang == null || mahang.trim().isEmpty() || soluong == null || soluong <= 0) {
            return;
        }

        String ma = mahang.trim();
        String ten = tenhang == null ? "" : tenhang.trim();
        long giaAnToan = gia == null || gia < 0 ? 0L : gia;

        giohang h = tim(ma);

        if (h != null) {
            h.setSoluong(h.getSoluong() + soluong);
            return;
        }

        ds.add(new giohang(ma, ten, giaAnToan, soluong));
    }

    // Cập nhật số lượng của 1 sách; số lượng <= 0 thì xóa khỏi giỏ
    public void capNhat(String mahang, long soluong) {
        giohang h = tim(mahang);

        if (h == null) {
            return;
        }

        if (soluong <= 0) {
            ds.remove(h);
        } else {
            h.setSoluong(soluong);
        }
    }

    public ArrayList<giohang> getDs() {
        return ds;
    }

    public void xoa(String mahang) throws Exception {
        giohang h = tim(mahang);

        if (h != null) {
            ds.remove(h);
        }
    }

    public void xoaTatCa() {
        ds.clear();
    }

    public Long tong() throws Exception {
        long tong = 0;

        for (giohang h : ds) {
            if (h != null) {
                tong += h.getThanhtien();
            }
        }

        return tong;
    }

    // Tổng số cuốn sách trong giỏ
    public long tongSoLuong() {
        long t = 0;

        for (giohang h : ds) {
            if (h != null) {
                t += h.getSoluong();
            }
        }

        return t;
    }

    public boolean rong() {
        return ds.isEmpty();
    }
}
