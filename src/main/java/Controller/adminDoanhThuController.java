package Controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import quantri.quantri;
import thongke.doanhthungay;
import thongke.doanhthuthang;
import thongke.sachbanchay;
import thongke.thongkebo;

@WebServlet("/adminDoanhThuController")
public class adminDoanhThuController extends HttpServlet {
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

        request.setAttribute("activeMenu", "doanhthu");

        try {
            Integer namChon = null;
            String namRaw = request.getParameter("nam");
            if (namRaw != null && !namRaw.trim().isEmpty() && !"all".equals(namRaw.trim())) {
                try {
                    namChon = Integer.valueOf(Integer.parseInt(namRaw.trim()));
                } catch (NumberFormatException ignore) {
                    namChon = null;
                }
            }

            thongkebo tkbo = new thongkebo();
            ArrayList<Integer> dsNam = tkbo.getDanhSachNam();
            ArrayList<doanhthuthang> dsThang = tkbo.getDoanhThuTheoThang(namChon);
            ArrayList<doanhthungay> dsNgay = tkbo.getDoanhThuTheoNgay(namChon);
            ArrayList<sachbanchay> dsTopSach = tkbo.getTopSachBanChay(10);

            long tongDoanhThuNam = 0L;
            int tongDonNam = 0;
            for (doanhthuthang dt : dsThang) {
                tongDoanhThuNam += dt.getDoanhThu();
                tongDonNam += dt.getSoDon();
            }

            request.setAttribute("namChon", namChon);
            request.setAttribute("dsNam", dsNam);
            request.setAttribute("dsThang", dsThang);
            request.setAttribute("dsNgay", dsNgay);
            request.setAttribute("dsTopSach", dsTopSach);
            request.setAttribute("tongDoanhThuNam", tongDoanhThuNam);
            request.setAttribute("tongDonNam", tongDonNam);
            request.setAttribute("tongSachBan", tkbo.getTongSachDaBan());

            request.getRequestDispatcher("adminDoanhThu.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("loi", "Không thể tải thống kê doanh thu: " + e.getMessage());
            request.setAttribute("dsNam", new ArrayList<Integer>());
            request.setAttribute("dsThang", new ArrayList<doanhthuthang>());
            request.setAttribute("dsNgay", new ArrayList<doanhthungay>());
            request.setAttribute("dsTopSach", new ArrayList<sachbanchay>());
            request.setAttribute("tongDoanhThuNam", 0L);
            request.setAttribute("tongDonNam", 0);
            request.setAttribute("tongSachBan", 0L);
            request.getRequestDispatcher("adminDoanhThu.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
