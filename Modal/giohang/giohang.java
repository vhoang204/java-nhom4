package giohang;

public class giohang {
    private String mahang;
    private String tenhang;
    private Long gia;
    private Long soluong;

    public giohang() {
    }

    public giohang(String mahang, String tenhang, Long gia, Long soluong) {
        this.mahang = mahang;
        this.tenhang = tenhang;
        this.gia = gia == null ? 0L : gia;
        this.soluong = soluong == null ? 0L : soluong;
    }

    public String getMahang() {
        return mahang;
    }

    public void setMahang(String mahang) {
        this.mahang = mahang;
    }

    public String getTenhang() {
        return tenhang;
    }

    public void setTenhang(String tenhang) {
        this.tenhang = tenhang;
    }

    public Long getGia() {
        return gia == null ? 0L : gia;
    }

    public void setGia(Long gia) {
        this.gia = gia == null ? 0L : gia;
    }

    public Long getSoluong() {
        return soluong == null ? 0L : soluong;
    }

    public void setSoluong(Long soluong) {
        this.soluong = soluong == null ? 0L : soluong;
    }

    public Long getThanhtien() {
        long g = gia == null ? 0L : gia.longValue();
        long sl = soluong == null ? 0L : soluong.longValue();
        return g * sl;
    }

    public void setThanhtien(Long thanhtien) {
    }
}
