package hoadon;

import java.util.ArrayList;
import java.util.Date;

/** Ánh xạ bảng hoadon (damua = false: chưa thanh toán, true: đã thanh toán). */
public class hoadon {
    private long mahoadon;
    private long makh;
    private String tenkh;
    private Date ngaymua;
    private boolean damua;
    private ArrayList<chitiethoadon> ds = new ArrayList<chitiethoadon>();

    public hoadon() {
        super();
    }

    public hoadon(long mahoadon, long makh, String tenkh, Date ngaymua, boolean damua) {
        this.mahoadon = mahoadon;
        this.makh = makh;
        this.tenkh = tenkh;
        this.ngaymua = ngaymua;
        this.damua = damua;
    }

    public long getMahoadon() { return mahoadon; }
    public void setMahoadon(long mahoadon) { this.mahoadon = mahoadon; }

    public long getMakh() { return makh; }
    public void setMakh(long makh) { this.makh = makh; }

    public String getTenkh() { return tenkh; }
    public void setTenkh(String tenkh) { this.tenkh = tenkh; }

    public Date getNgaymua() { return ngaymua; }
    public void setNgaymua(Date ngaymua) { this.ngaymua = ngaymua; }

    public boolean isDamua() { return damua; }
    public void setDamua(boolean damua) { this.damua = damua; }

    public ArrayList<chitiethoadon> getDs() { return ds; }

    public long getTongtien() {
        long t = 0;
        for (chitiethoadon c : ds) {
            t += c.getThanhtien();
        }
        return t;
    }

    public String getTrangthai() {
        return damua ? "Đã thanh toán" : "Chưa thanh toán";
    }
}