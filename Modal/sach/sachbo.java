package sach;

import java.util.ArrayList;

public class sachbo {

    sachdao sdao = new sachdao();

    public ArrayList<sach> getSach() throws Exception {
        return sdao.getSach();
    }

    // Tìm sách theo mã loại (rỗng -> trả về tất cả)
    public ArrayList<sach> TimMa(String maloai) throws Exception {
        if (maloai == null || maloai.trim().isEmpty()) {
            return sdao.getSach();
        }
        return sdao.getSachTheoLoai(maloai.trim());
    }

    // Tìm theo tên sách hoặc tác giả (rỗng -> trả về tất cả)
    public ArrayList<sach> Tim(String key) throws Exception {
        if (key == null || key.trim().isEmpty()) {
            return sdao.getSach();
        }
        return sdao.timSach(key);
    }

    public sach getTheoMa(String masach) throws Exception {
        if (masach == null || masach.trim().isEmpty()) {
            return null;
        }
        return sdao.getSachTheoMa(masach.trim());
    }

    // 1 = thành công, -1 = trùng mã sách
    public int Them(sach s) throws Exception {
        kiemTra(s);
        return sdao.Them(s);
    }

    // anh == null -> giữ ảnh cũ
    public int Sua(sach s) throws Exception {
        kiemTra(s);
        return sdao.Sua(s);
    }

    // 1 = thành công, 0 = không tìm thấy, -1 = sách đã có trong hóa đơn
    public int Xoa(String masach) throws Exception {
        if (masach == null || masach.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã sách không hợp lệ!");
        }
        return sdao.Xoa(masach.trim());
    }

    // Chuẩn hóa + kiểm tra dữ liệu theo đúng độ dài cột trong DB (nvarchar(50))
    private void kiemTra(sach s) {
        if (s == null) {
            throw new IllegalArgumentException("Dữ liệu sách không hợp lệ!");
        }

        s.setMasach(trim(s.getMasach()));
        s.setTensach(trim(s.getTensach()));
        s.setTacgia(trim(s.getTacgia()));
        s.setMaloai(trim(s.getMaloai()));
        s.setSotap(trim(s.getSotap()));
        s.setAnh(s.getAnh() == null || s.getAnh().trim().isEmpty() ? null : s.getAnh().trim());

        if (s.getMasach().isEmpty()) {
            throw new IllegalArgumentException("Vui lòng nhập mã sách!");
        }
        if (s.getTensach().isEmpty()) {
            throw new IllegalArgumentException("Vui lòng nhập tên sách!");
        }
        if (s.getMaloai().isEmpty()) {
            throw new IllegalArgumentException("Vui lòng chọn loại sách!");
        }
        if (s.getGia() == null || s.getGia() < 0) {
            throw new IllegalArgumentException("Giá sách không hợp lệ!");
        }
        if (s.getSoluong() == null || s.getSoluong() < 0) {
            throw new IllegalArgumentException("Số lượng sách không hợp lệ!");
        }
        if (s.getMasach().length() > 50 || s.getTensach().length() > 50
                || s.getTacgia().length() > 50 || s.getMaloai().length() > 50
                || s.getSotap().length() > 50
                || (s.getAnh() != null && s.getAnh().length() > 50)) {
            throw new IllegalArgumentException("Các trường văn bản tối đa 50 ký tự!");
        }
    }

    private String trim(String s) {
        return s == null ? "" : s.trim();
    }
}