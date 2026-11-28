package loai;

import java.util.ArrayList;

public class loaibo {

    loaidao ldao = new loaidao();

    public ArrayList<loai> getloai() throws Exception {
        return ldao.getloai();
    }

    public loai getTheoMa(String maloai) throws Exception {
        if (maloai == null || maloai.trim().isEmpty()) {
            return null;
        }
        return ldao.getTheoMa(maloai.trim());
    }

    // 1 = thành công, -1 = trùng mã
    public int Them(String maloai, String tenloai) throws Exception {
        kiemTra(maloai, tenloai);
        return ldao.Them(maloai.trim(), tenloai.trim());
    }

    public int Sua(String maloai, String tenloai) throws Exception {
        kiemTra(maloai, tenloai);
        return ldao.Sua(maloai.trim(), tenloai.trim());
    }

    // 1 = thành công, 0 = không tìm thấy, -1 = loại còn sách
    public int Xoa(String maloai) throws Exception {
        if (maloai == null || maloai.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã loại không hợp lệ!");
        }
        return ldao.Xoa(maloai.trim());
    }

    private void kiemTra(String maloai, String tenloai) {
        if (maloai == null || maloai.trim().isEmpty()) {
            throw new IllegalArgumentException("Vui lòng nhập mã loại!");
        }
        if (tenloai == null || tenloai.trim().isEmpty()) {
            throw new IllegalArgumentException("Vui lòng nhập tên loại!");
        }
        if (maloai.trim().length() > 50 || tenloai.trim().length() > 50) {
            throw new IllegalArgumentException("Mã loại và tên loại tối đa 50 ký tự!");
        }
    }
}