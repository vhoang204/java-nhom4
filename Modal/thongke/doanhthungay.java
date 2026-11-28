package thongke;

import java.util.Date;

public class doanhthungay {
    private Date ngay;
    private int soDon;
    private long doanhThu;

    public doanhthungay() {
    }

    public doanhthungay(Date ngay, int soDon, long doanhThu) {
        this.ngay = ngay;
        this.soDon = soDon;
        this.doanhThu = doanhThu;
    }

    public Date getNgay() {
        return ngay;
    }

    public void setNgay(Date ngay) {
        this.ngay = ngay;
    }

    public int getSoDon() {
        return soDon;
    }

    public void setSoDon(int soDon) {
        this.soDon = soDon;
    }

    public long getDoanhThu() {
        return doanhThu;
    }

    public void setDoanhThu(long doanhThu) {
        this.doanhThu = doanhThu;
    }
}
