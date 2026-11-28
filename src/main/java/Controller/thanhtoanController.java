package Controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import giohang.giohangbo;
import hoadon.hoadonbo;
import khachhang.khachhang;

@WebServlet("/thanhtoanController")
public class thanhtoanController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        HttpSession session = request.getSession();
        khachhang kh = (khachhang) session.getAttribute("un");
        if (kh == null) {
            session.setAttribute("redirectAfterLogin", "thanhtoanController");
            response.sendRedirect("dangnhapController");
            return;
        }

        giohangbo gh = (giohangbo) session.getAttribute("gh");
        if (gh == null || gh.rong()) {
            response.sendRedirect("giohangController?action=xem");
            return;
        }

        request.getRequestDispatcher("thanhtoan.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        HttpSession session = request.getSession();
        khachhang kh = (khachhang) session.getAttribute("un");
        if (kh == null) {
            session.setAttribute("redirectAfterLogin", "thanhtoanController");
            response.sendRedirect("dangnhapController");
            return;
        }

        giohangbo gh = (giohangbo) session.getAttribute("gh");
        if (gh == null || gh.rong()) {
            response.sendRedirect("giohangController?action=xem");
            return;
        }

        if (kh.getMakh() == null) {
            request.setAttribute("loi", "Không xác định được mã khách hàng! Vui lòng đăng nhập lại.");
            request.getRequestDispatcher("thanhtoan.jsp").forward(request, response);
            return;
        }

        try {
            hoadonbo hbo = new hoadonbo();
            long maHD = hbo.DatHang(kh.getMakh().longValue(), gh);

            session.removeAttribute("gh");
            response.sendRedirect("lichsuController?newHd=" + maHD);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("loi", "Thanh toán thất bại: " + e.getMessage());
            request.getRequestDispatcher("thanhtoan.jsp").forward(request, response);
        }
    }
}
