package Controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import quantri.quantri;
import quantri.quantribo;

@WebServlet("/adminDangNhapController")
public class adminDangNhapController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        HttpSession session = request.getSession();
        String action = request.getParameter("action");

        if ("dangxuat".equals(action)) {
            session.removeAttribute("admin");
            response.sendRedirect("adminDangNhapController");
            return;
        }

        quantri q = (quantri) session.getAttribute("admin");
        if (q != null && q.isAdmin()) {
            response.sendRedirect("adminDashboardController");
            return;
        }

        request.getRequestDispatcher("adminDangNhap.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        String un = request.getParameter("txtun");
        String pass = request.getParameter("txtpass");

        if (un == null || un.trim().isEmpty() || pass == null || pass.isEmpty()) {
            request.setAttribute("loi", "Vui lòng nhập tên đăng nhập và mật khẩu quản trị!");
            request.getRequestDispatcher("adminDangNhap.jsp").forward(request, response);
            return;
        }

        try {
            quantribo qbo = new quantribo();
            quantri q = qbo.KtDangNhap(un.trim(), pass);

            if (q == null) {
                request.setAttribute("loi", "Tên đăng nhập hoặc mật khẩu không đúng!");
                request.getRequestDispatcher("adminDangNhap.jsp").forward(request, response);
                return;
            }

            if (!q.isAdmin()) {
                request.setAttribute("loi", "Tài khoản \"" + q.getTendangnhap() + "\" không có quyền quản trị!");
                request.getRequestDispatcher("adminDangNhap.jsp").forward(request, response);
                return;
            }

            HttpSession session = request.getSession();
            session.setAttribute("admin", q);
            response.sendRedirect("adminDashboardController");

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("loi", "Lỗi kết nối khi đăng nhập quản trị: " + e.getMessage());
            request.getRequestDispatcher("adminDangNhap.jsp").forward(request, response);
        }
    }
}
