package thongke;

public class danhmucthongke {
    private String maloai;
    private String tenloai;
    private int soDauSach;
    private long tongTonKho;
    private double phanTram;

    public danhmucthongke() {
    }

    public danhmucthongke(String maloai, String tenloai, int soDauSach, long tongTonKho, double phanTram) {
        this.maloai = maloai;
        this.tenloai = tenloai;
        this.soDauSach = soDauSach;
        this.tongTonKho = tongTonKho;
        this.phanTram = phanTram;
    }

    public String getMaloai() {
        return maloai;
    }

    public void setMaloai(String maloai) {
        this.maloai = maloai;
    }

    public String getTenloai() {
        return tenloai;
    }

    public void setTenloai(String tenloai) {
        this.tenloai = tenloai;
    }

    public int getSoDauSach() {
        return soDauSach;
    }

    public void setSoDauSach(int soDauSach) {
        this.soDauSach = soDauSach;
    }

    public long getTongTonKho() {
        return tongTonKho;
    }

    public void setTongTonKho(long tongTonKho) {
        this.tongTonKho = tongTonKho;
    }

    public double getPhanTram() {
        return phanTram;
    }

    public void setPhanTram(double phanTram) {
        this.phanTram = phanTram;
    }
}
