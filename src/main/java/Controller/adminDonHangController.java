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
import quantri.quantri;

@WebServlet("/adminDonHangController")
public class adminDonHangController extends HttpServlet {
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

        request.setAttribute("activeMenu", "donhang");

        try {
            String trangthai = request.getParameter("trangthai");
            Boolean damuaFilter = null;
            if ("chuaduyet".equals(trangthai)) {
                damuaFilter = Boolean.FALSE;
            } else if ("daduyet".equals(trangthai)) {
                damuaFilter = Boolean.TRUE;
            } else {
                trangthai = "all";
            }

            Object msg = session.getAttribute("adminDhMsg");
            if (msg != null) {
                request.setAttribute("thongbao", msg.toString());
                session.removeAttribute("adminDhMsg");
            }
            Object err = session.getAttribute("adminDhErr");
            if (err != null) {
                request.setAttribute("loi", err.toString());
                session.removeAttribute("adminDhErr");
            }

            hoadonbo hbo = new hoadonbo();
            ArrayList<hoadon> dshoadon = hbo.getTatCa(damuaFilter);

            request.setAttribute("trangthai", trangthai);
            request.setAttribute("dshoadon", dshoadon);
            request.getRequestDispatcher("adminDonHang.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("loi", "Lỗi tải danh sách đơn hàng: " + e.getMessage());
            request.setAttribute("dshoadon", new ArrayList<hoadon>());
            request.getRequestDispatcher("adminDonHang.jsp").forward(request, response);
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
        String mahdRaw = request.getParameter("mahd");
        String trangthai = request.getParameter("trangthai");

        try {
            if ("xacnhan".equals(action) && mahdRaw != null && !mahdRaw.trim().isEmpty()) {
                long mahd = Long.parseLong(mahdRaw.trim());
                hoadonbo hbo = new hoadonbo();
                int kq = hbo.XacNhan(mahd);
                if (kq > 0) {
                    session.setAttribute("adminDhMsg", "Đã xác nhận thanh toán cho hóa đơn #" + mahd + ".");
                } else {
                    session.setAttribute("adminDhErr", "Hóa đơn #" + mahd + " không tồn tại hoặc đã được xác nhận trước đó.");
                }
            }
        } catch (NumberFormatException e) {
            session.setAttribute("adminDhErr", "Mã hóa đơn không hợp lệ!");
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("adminDhErr", "Lỗi xác nhận đơn hàng: " + e.getMessage());
        }

        String back = "adminDonHangController";
        if (trangthai != null && !trangthai.trim().isEmpty()) {
            back += "?trangthai=" + trangthai.trim();
        }
        response.sendRedirect(back);
    }
}
