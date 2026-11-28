package quantri;

/** Ánh xạ bảng DangNhap(TenDangNhap, MatKhau, Quyen). Quyen = true (1) được xem là quản trị viên. */
public class quantri {
    private String tendangnhap;
    private String matkhau;
    private boolean quyen;

    public quantri() {
        super();
    }

    public quantri(String tendangnhap, String matkhau, boolean quyen) {
        this.tendangnhap = tendangnhap;
        this.matkhau = matkhau;
        this.quyen = quyen;
    }

    public String getTendangnhap() { return tendangnhap; }
    public void setTendangnhap(String tendangnhap) { this.tendangnhap = tendangnhap; }

    public String getMatkhau() { return matkhau; }
    public void setMatkhau(String matkhau) { this.matkhau = matkhau; }

    public boolean isQuyen() { return quyen; }
    public void setQuyen(boolean quyen) { this.quyen = quyen; }

    public boolean isAdmin() { return quyen; }
}