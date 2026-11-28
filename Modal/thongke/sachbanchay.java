package thongke;

public class sachbanchay {
    private String masach;
    private String tensach;
    private String tacgia;
    private String tenloai;
    private long soLuongBan;
    private long doanhThu;

    public sachbanchay() {
    }

    public sachbanchay(String masach, String tensach, String tacgia, String tenloai, long soLuongBan, long doanhThu) {
        this.masach = masach;
        this.tensach = tensach;
        this.tacgia = tacgia;
        this.tenloai = tenloai;
        this.soLuongBan = soLuongBan;
        this.doanhThu = doanhThu;
    }

    public String getMasach() {
        return masach;
    }

    public void setMasach(String masach) {
        this.masach = masach;
    }

    public String getTensach() {
        return tensach;
    }

    public void setTensach(String tensach) {
        this.tensach = tensach;
    }

    public String getTacgia() {
        return tacgia;
    }

    public void setTacgia(String tacgia) {
        this.tacgia = tacgia;
    }

    public String getTenloai() {
        return tenloai;
    }

    public void setTenloai(String tenloai) {
        this.tenloai = tenloai;
    }

    public long getSoLuongBan() {
        return soLuongBan;
    }

    public void setSoLuongBan(long soLuongBan) {
        this.soLuongBan = soLuongBan;
    }

    public long getDoanhThu() {
        return doanhThu;
    }

    public void setDoanhThu(long doanhThu) {
        this.doanhThu = doanhThu;
    }
}
