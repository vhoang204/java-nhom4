package Controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import khachhang.khachhang;
import khachhang.khachhangbo;
import quantri.quantri;

@WebServlet("/adminKhachHangController")
public class adminKhachHangController extends HttpServlet {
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

        request.setAttribute("activeMenu", "khachhang");

        try {
            String key = request.getParameter("txttk");
            if (key != null) {
                key = key.trim();
            }

            khachhangbo khbo = new khachhangbo();
            ArrayList<khachhang> dskh = khbo.getDanhSach(key);

            request.setAttribute("txttk", key == null ? "" : key);
            request.setAttribute("dskh", dskh);
            request.getRequestDispatcher("adminKhachHang.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("loi", "Không thể tải danh sách khách hàng: " + e.getMessage());
            request.setAttribute("dskh", new ArrayList<khachhang>());
            request.getRequestDispatcher("adminKhachHang.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
