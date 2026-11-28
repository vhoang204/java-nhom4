package thongke;

public class doanhthuthang {
    private int thang;
    private int soDon;
    private long doanhThu;

    public doanhthuthang() {
    }

    public doanhthuthang(int thang, int soDon, long doanhThu) {
        this.thang = thang;
        this.soDon = soDon;
        this.doanhThu = doanhThu;
    }

    public int getThang() {
        return thang;
    }

    public void setThang(int thang) {
        this.thang = thang;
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
