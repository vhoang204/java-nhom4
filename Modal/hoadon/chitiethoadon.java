package hoadon;

/** Ánh xạ bảng ChiTietHoaDon (kèm tên sách và giá hiện tại lấy từ bảng sach). */
public class chitiethoadon {
    private long machitiet;
    private long mahoadon;
    private String masach;
    private String tensach;
    private long gia;
    private long soluongmua;

    public chitiethoadon() {
        super();
    }

    public chitiethoadon(long machitiet, long mahoadon, String masach,
                         String tensach, long gia, long soluongmua) {
        this.machitiet = machitiet;
        this.mahoadon = mahoadon;
        this.masach = masach;
        this.tensach = tensach;
        this.gia = gia;
        this.soluongmua = soluongmua;
    }

    public long getMachitiet() { return machitiet; }
    public void setMachitiet(long machitiet) { this.machitiet = machitiet; }

    public long getMahoadon() { return mahoadon; }
    public void setMahoadon(long mahoadon) { this.mahoadon = mahoadon; }

    public String getMasach() { return masach; }
    public void setMasach(String masach) { this.masach = masach; }

    public String getTensach() { return tensach; }
    public void setTensach(String tensach) { this.tensach = tensach; }

    public long getGia() { return gia; }
    public void setGia(long gia) { this.gia = gia; }

    public long getSoluongmua() { return soluongmua; }
    public void setSoluongmua(long soluongmua) { this.soluongmua = soluongmua; }

    public long getThanhtien() { return gia * soluongmua; }
}