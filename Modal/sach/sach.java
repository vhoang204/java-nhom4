package sach;

import java.util.Date;

public class sach {
    private String masach;
    private String tensach;
    private String tacgia;
    private Long gia;
    private Long soluong;
    private String anh;
    private String maloai;
    private String sotap;
    private Date ngaynhap;

    public sach() {
        super();
    }

    // Constructor cũ (7 tham số) - giữ lại để code cũ không bị lỗi
    public sach(String masach, String tensach, String tacgia, Long gia, Long soluong, String anh, String maloai) {
        super();
        this.masach = masach;
        this.tensach = tensach;
        this.tacgia = tacgia;
        this.gia = gia;
        this.soluong = soluong;
        this.anh = anh;
        this.maloai = maloai;
    }

    // Constructor đầy đủ theo bảng sach
    public sach(String masach, String tensach, String tacgia, Long gia, Long soluong, String anh,
                String maloai, String sotap, Date ngaynhap) {
        this(masach, tensach, tacgia, gia, soluong, anh, maloai);
        this.sotap = sotap;
        this.ngaynhap = ngaynhap;
    }

    public String getMasach() { return masach; }
    public void setMasach(String masach) { this.masach = masach; }

    public String getTensach() { return tensach; }
    public void setTensach(String tensach) { this.tensach = tensach; }

    public String getTacgia() { return tacgia; }
    public void setTacgia(String tacgia) { this.tacgia = tacgia; }

    public Long getGia() { return gia; }
    public void setGia(Long gia) { this.gia = gia; }

    public Long getSoluong() { return soluong; }
    public void setSoluong(Long soluong) { this.soluong = soluong; }

    public String getAnh() { return anh; }
    public void setAnh(String anh) { this.anh = anh; }

    public String getMaloai() { return maloai; }
    public void setMaloai(String maloai) { this.maloai = maloai; }

    public String getSotap() { return sotap; }
    public void setSotap(String sotap) { this.sotap = sotap; }

    public Date getNgaynhap() { return ngaynhap; }
    public void setNgaynhap(Date ngaynhap) { this.ngaynhap = ngaynhap; }
}