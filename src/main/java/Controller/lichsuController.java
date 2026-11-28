package Controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import hoadon.hoadon;
import hoadon.hoadonbo;
import khachhang.khachhang;

@WebServlet("/lichsuController")
public class lichsuController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        HttpSession session = request.getSession();
        khachhang kh = (khachhang) session.getAttribute("un");

        if (kh == null || kh.getMakh() == null) {
            session.setAttribute("redirectAfterLogin", "lichsuController");
            response.sendRedirect("dangnhapController");
            return;
        }

        try {
            hoadonbo hbo = new hoadonbo();
            ArrayList<hoadon> dshoadon = hbo.getTheoKhachHang(kh.getMakh().longValue());
            request.setAttribute("dshoadon", dshoadon);

            String newHd = request.getParameter("newHd");
            if (newHd != null && !newHd.trim().isEmpty()) {
                request.setAttribute("thongbao",
                        "Đặt hàng thành công! Mã hóa đơn #" + newHd.trim() + " đang chờ xác nhận thanh toán.");
            }

            request.getRequestDispatcher("lichsu.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("loi", "Không thể tải lịch sử mua hàng: " + e.getMessage());
            request.setAttribute("dshoadon", new ArrayList<hoadon>());
            request.getRequestDispatcher("lichsu.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
