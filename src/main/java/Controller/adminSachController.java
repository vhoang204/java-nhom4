package Controller;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

import loai.loai;
import loai.loaibo;
import quantri.quantri;
import sach.sach;
import sach.sachbo;

@WebServlet("/adminSachController")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,
    maxFileSize = 1024 * 1024 * 10,
    maxRequestSize = 1024 * 1024 * 20
)
public class adminSachController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private boolean laAdmin(HttpSession session) {
        if (session == null) {
            return false;
        }
        Object obj = session.getAttribute("admin");
        if (!(obj instanceof quantri)) {
            return false;
        }
        return ((quantri) obj).isAdmin();
    }

    private String luuAnhUpload(HttpServletRequest request) throws IOException, ServletException {
        Part filePart = request.getPart("anhFile");
        if (filePart == null || filePart.getSize() <= 0) {
            return null;
        }

        String submitted = filePart.getSubmittedFileName();
        if (submitted == null || submitted.trim().isEmpty()) {
            return null;
        }

        String baseName = Paths.get(submitted).getFileName().toString().trim();
        baseName = baseName.replaceAll("[^a-zA-Z0-9._-]", "_");
        if (baseName.isEmpty()) {
            return null;
        }

        if (baseName.length() > 39) {
            int dot = baseName.lastIndexOf('.');
            String ext = dot > 0 ? baseName.substring(dot) : "";
            int keep = Math.max(1, 39 - ext.length());
            baseName = baseName.substring(0, Math.min(keep, baseName.length())) + ext;
        }

        String realDir = getServletContext().getRealPath("/image_sach");
        if (realDir != null) {
            File dir = new File(realDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            File dest = new File(dir, baseName);
            try (InputStream in = filePart.getInputStream()) {
                Files.copy(in, dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
        }

        return "image_sach/" + baseName;
    }

    private long parseLongNonNegative(String raw, String fieldName) {
        if (raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException("Vui lòng nhập " + fieldName + "!");
        }
        try {
            long val = Long.parseLong(raw.trim());
            if (val < 0) {
                throw new IllegalArgumentException(fieldName + " không được âm!");
            }
            return val;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(fieldName + " phải là số nguyên hợp lệ!");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        HttpSession session = request.getSession();
        if (!laAdmin(session)) {
            response.sendRedirect("adminDangNhapController");
            return;
        }

        request.setAttribute("activeMenu", "sach");

        try {
            sachbo sbo = new sachbo();
            loaibo lbo = new loaibo();

            String editMa = request.getParameter("edit");
            if (editMa != null && !editMa.trim().isEmpty()) {
                sach editSach = sbo.getTheoMa(editMa.trim());
                request.setAttribute("editSach", editSach);
            }

            Object msg = session.getAttribute("adminSachMsg");
            if (msg != null) {
                request.setAttribute("thongbao", msg.toString());
                session.removeAttribute("adminSachMsg");
            }
            Object err = session.getAttribute("adminSachErr");
            if (err != null) {
                request.setAttribute("loi", err.toString());
                session.removeAttribute("adminSachErr");
            }

            String key = request.getParameter("txttk");
            ArrayList<sach> dssach;
            if (key != null && !key.trim().isEmpty()) {
                dssach = sbo.Tim(key.trim());
                request.setAttribute("txttk", key.trim());
            } else {
                dssach = sbo.getSach();
            }

            request.setAttribute("dssach", dssach);
            request.setAttribute("dsloai", lbo.getloai());
            request.getRequestDispatcher("adminSach.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("loi", "Lỗi tải danh sách sách: " + e.getMessage());
            request.setAttribute("dssach", new ArrayList<sach>());
            request.setAttribute("dsloai", new ArrayList<loai>());
            request.getRequestDispatcher("adminSach.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        HttpSession session = request.getSession();
        if (!laAdmin(session)) {
            response.sendRedirect("adminDangNhapController");
            return;
        }

        String action = request.getParameter("action");

        try {
            sachbo sbo = new sachbo();

            if ("xoa".equals(action)) {
                String masach = request.getParameter("masach");
                int kq = sbo.Xoa(masach);
                if (kq == -1) {
                    session.setAttribute("adminSachErr",
                            "Không thể xóa sách \"" + masach + "\" vì đã tồn tại trong chi tiết hóa đơn!");
                } else if (kq > 0) {
                    session.setAttribute("adminSachMsg", "Đã xóa sách \"" + masach + "\" thành công.");
                } else {
                    session.setAttribute("adminSachErr", "Không tìm thấy sách cần xóa.");
                }
                response.sendRedirect("adminSachController");
                return;
            }

            String masach = request.getParameter("masach");
            String tensach = request.getParameter("tensach");
            String tacgia = request.getParameter("tacgia");
            String maloai = request.getParameter("maloai");
            String sotap = request.getParameter("sotap");
            long gia = parseLongNonNegative(request.getParameter("gia"), "Giá sách");
            long soluong = parseLongNonNegative(request.getParameter("soluong"), "Số lượng");

            String anhPath = luuAnhUpload(request);
            if (anhPath == null) {
                String anhText = request.getParameter("anhText");
                if (anhText != null && !anhText.trim().isEmpty()) {
                    anhPath = anhText.trim();
                }
            }

            sach s = new sach(masach, tensach, tacgia, gia, soluong, anhPath, maloai, sotap, null);

            if ("them".equals(action)) {
                int kq = sbo.Them(s);
                if (kq == -1) {
                    session.setAttribute("adminSachErr", "Mã sách \"" + masach + "\" đã tồn tại!");
                } else if (kq > 0) {
                    session.setAttribute("adminSachMsg", "Đã thêm sách \"" + tensach + "\" thành công.");
                } else {
                    session.setAttribute("adminSachErr", "Không thể thêm sách.");
                }
            } else if ("sua".equals(action)) {
                int kq = sbo.Sua(s);
                if (kq > 0) {
                    session.setAttribute("adminSachMsg", "Đã cập nhật sách \"" + masach + "\" thành công.");
                } else {
                    session.setAttribute("adminSachErr", "Không tìm thấy sách cần cập nhật.");
                }
            }
        } catch (IllegalArgumentException e) {
            session.setAttribute("adminSachErr", e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("adminSachErr", "Lỗi xử lý sách: " + e.getMessage());
        }

        response.sendRedirect("adminSachController");
    }
}
