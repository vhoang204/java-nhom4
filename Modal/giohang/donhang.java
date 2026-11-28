
package giohang;

import java.util.ArrayList;
import java.util.Date;

public class donhang {
    private ArrayList<giohang> ds;
    private Date ngaymua;
    private Long tongtien;

    public donhang(ArrayList<giohang> ds, Long tongtien) {
        this.ds = new ArrayList<giohang>();

        for (giohang h : ds) {
            this.ds.add(new giohang(
                h.getMahang(),
                h.getTenhang(),
                h.getGia(),
                h.getSoluong()
            ));
        }

        this.tongtien = tongtien;
        this.ngaymua = new Date();
    }

    public ArrayList<giohang> getDs() {
        return ds;
    }

    public Date getNgaymua() {
        return ngaymua;
    }

    public Long getTongtien() {
        return tongtien;
    }
}
