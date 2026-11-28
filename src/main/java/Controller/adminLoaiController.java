package Controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import loai.loai;
import loai.loaibo;
import quantri.quantri;

@WebServlet("/adminLoaiController")
public class adminLoaiController extends HttpServlet {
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

        request.setAttribute("activeMenu", "loai");

        try {
            loaibo lbo = new loaibo();

            String editMa = request.getParameter("edit");
            if (editMa != null && !editMa.trim().isEmpty()) {
                loai editLoai = lbo.getTheoMa(editMa.trim());
                request.setAttribute("editLoai", editLoai);
            }

            Object msg = session.getAttribute("adminLoaiMsg");
            if (msg != null) {
                request.setAttribute("thongbao", msg.toString());
                session.removeAttribute("adminLoaiMsg");
            }
            Object err = session.getAttribute("adminLoaiErr");
            if (err != null) {
                request.setAttribute("loi", err.toString());
                session.removeAttribute("adminLoaiErr");
            }

            ArrayList<loai> dsloai = lbo.getloai();
            request.setAttribute("dsloai", dsloai);
            request.getRequestDispatcher("adminLoai.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("loi", "Lỗi tải danh sách loại: " + e.getMessage());
            request.setAttribute("dsloai", new ArrayList<loai>());
            request.getRequestDispatcher("adminLoai.jsp").forward(request, response);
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
        String maloai = request.getParameter("maloai");
        String tenloai = request.getParameter("tenloai");

        try {
            loaibo lbo = new loaibo();

            if ("them".equals(action)) {
                int kq = lbo.Them(maloai, tenloai);
                if (kq == -1) {
                    session.setAttribute("adminLoaiErr", "Mã loại \"" + maloai + "\" đã tồn tại!");
                } else if (kq > 0) {
                    session.setAttribute("adminLoaiMsg", "Đã thêm loại sách \"" + tenloai + "\" thành công.");
                } else {
                    session.setAttribute("adminLoaiErr", "Không thể thêm loại sách.");
                }
            } else if ("sua".equals(action)) {
                int kq = lbo.Sua(maloai, tenloai);
                if (kq > 0) {
                    session.setAttribute("adminLoaiMsg", "Đã cập nhật loại sách \"" + maloai + "\" thành công.");
                } else {
                    session.setAttribute("adminLoaiErr", "Không tìm thấy loại sách cần cập nhật.");
                }
            } else if ("xoa".equals(action)) {
                int kq = lbo.Xoa(maloai);
                if (kq == -1) {
                    session.setAttribute("adminLoaiErr", "Không thể xóa loại \"" + maloai + "\" vì vẫn còn sách thuộc loại này!");
                } else if (kq > 0) {
                    session.setAttribute("adminLoaiMsg", "Đã xóa loại sách \"" + maloai + "\" thành công.");
                } else {
                    session.setAttribute("adminLoaiErr", "Không tìm thấy loại sách cần xóa.");
                }
            }
        } catch (IllegalArgumentException e) {
            session.setAttribute("adminLoaiErr", e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("adminLoaiErr", "Lỗi xử lý loại sách: " + e.getMessage());
        }

        response.sendRedirect("adminLoaiController");
    }
}
