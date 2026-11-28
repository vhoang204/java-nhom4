package khachhang;

public class khachhang {
    private Long makh;
    private String hoten;
    private String diachi;
    private String sodt;
    private String email;
    private String tendn;
    private String pass;
    private int soDonHang;

    public khachhang() {
        super();
    }

    public khachhang(Long makh, String hoten, String diachi,
                     String sodt, String email, String tendn, String pass) {
        this.makh = makh;
        this.hoten = hoten;
        this.diachi = diachi;
        this.sodt = sodt;
        this.email = email;
        this.tendn = tendn;
        this.pass = pass;
    }

    public khachhang(Long makh, String hoten, String diachi,
                     String sodt, String email, String tendn, String pass, int soDonHang) {
        this(makh, hoten, diachi, sodt, email, tendn, pass);
        this.soDonHang = soDonHang;
    }

    public Long getMakh() { return makh; }
    public void setMakh(Long makh) { this.makh = makh; }

    public String getHoten() { return hoten; }
    public void setHoten(String hoten) { this.hoten = hoten; }

    public String getDiachi() { return diachi; }
    public void setDiachi(String diachi) { this.diachi = diachi; }

    public String getSodt() { return sodt; }
    public void setSodt(String sodt) { this.sodt = sodt; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTendn() { return tendn; }
    public void setTendn(String tendn) { this.tendn = tendn; }

    public String getPass() { return pass; }
    public void setPass(String pass) { this.pass = pass; }

    public int getSoDonHang() { return soDonHang; }
    public void setSoDonHang(int soDonHang) { this.soDonHang = soDonHang; }
}
