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
import thongke.danhmucthongke;
import thongke.doanhthuthang;
import thongke.thongkebo;

@WebServlet("/adminDashboardController")
public class adminDashboardController extends HttpServlet {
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

        request.setAttribute("activeMenu", "dashboard");

        try {
            thongkebo tkbo = new thongkebo();
            hoadonbo hbo = new hoadonbo();

            long tongDoanhThu = tkbo.getTongDoanhThu();
            long tongDonHang = tkbo.getTongDonHang();
            long tongSachBan = tkbo.getTongSachDaBan();
            long tongKhachHang = tkbo.getTongKhachHang();

            ArrayList<doanhthuthang> dsDoanhThuThang = tkbo.getDoanhThuTheoThang(null);
            ArrayList<danhmucthongke> dsDanhMuc = tkbo.getThongKeDanhMuc();
            ArrayList<hoadon> tatCaDon = hbo.getTatCa(null);
            ArrayList<hoadon> donGanDay = new ArrayList<hoadon>();
            int limit = Math.min(8, tatCaDon.size());
            for (int i = 0; i < limit; i++) {
                donGanDay.add(tatCaDon.get(i));
            }

            request.setAttribute("tongDoanhThu", tongDoanhThu);
            request.setAttribute("tongDonHang", tongDonHang);
            request.setAttribute("tongSachBan", tongSachBan);
            request.setAttribute("tongKhachHang", tongKhachHang);
            request.setAttribute("dsDoanhThuThang", dsDoanhThuThang);
            request.setAttribute("dsDanhMuc", dsDanhMuc);
            request.setAttribute("donGanDay", donGanDay);

            request.getRequestDispatcher("TcAdmin.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("loi", "Không thể tải dữ liệu Dashboard: " + e.getMessage());
            request.setAttribute("tongDoanhThu", 0L);
            request.setAttribute("tongDonHang", 0L);
            request.setAttribute("tongSachBan", 0L);
            request.setAttribute("tongKhachHang", 0L);
            request.setAttribute("dsDoanhThuThang", new ArrayList<doanhthuthang>());
            request.setAttribute("dsDanhMuc", new ArrayList<danhmucthongke>());
            request.setAttribute("donGanDay", new ArrayList<hoadon>());
            request.getRequestDispatcher("TcAdmin.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
