package Controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import khachhang.khachhang;
import khachhang.khachhangbo;

@WebServlet("/dangnhapController")
public class dangnhapController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public dangnhapController() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        HttpSession session = request.getSession();
        if (session.getAttribute("un") != null) {
            response.sendRedirect("tcController");
            return;
        }

        if ("1".equals(request.getParameter("dk"))) {
            request.setAttribute("thongbao", "Đăng ký tài khoản thành công! Vui lòng đăng nhập.");
        }

        request.getRequestDispatcher("dangnhap.jsp").forward(request, response);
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
            request.setAttribute("loi", "Vui lòng nhập tên đăng nhập và mật khẩu!");
            request.getRequestDispatcher("dangnhap.jsp").forward(request, response);
            return;
        }

        try {
            khachhangbo khbo = new khachhangbo();
            khachhang kh = khbo.KtDangNhap(un.trim(), pass);

            if (kh != null) {
                HttpSession session = request.getSession();
                session.setAttribute("un", kh);

                String next = (String) session.getAttribute("redirectAfterLogin");
                if (next != null && !next.trim().isEmpty()) {
                    session.removeAttribute("redirectAfterLogin");
                    response.sendRedirect(next);
                } else {
                    response.sendRedirect("tcController");
                }
            } else {
                request.setAttribute("loi", "Tên đăng nhập hoặc mật khẩu không đúng!");
                request.getRequestDispatcher("dangnhap.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("loi", "Lỗi kết nối khi đăng nhập: " + e.getMessage());
            request.getRequestDispatcher("dangnhap.jsp").forward(request, response);
        }
    }
}
