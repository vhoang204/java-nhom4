package Controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import loai.loaibo;
import sach.sach;
import sach.sachbo;

@WebServlet("/tcController")
public class tcController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        try {
            loaibo lbo = new loaibo();
            request.setAttribute("dsloai", lbo.getloai());

            String ml = request.getParameter("ml");
            String key = request.getParameter("txttk");

            sachbo sbo = new sachbo();
            ArrayList<sach> ds;

            if (ml != null && !ml.trim().isEmpty()) {
                ml = ml.trim();
                ds = sbo.TimMa(ml);
                request.setAttribute("mlSelected", ml);
            } else if (key != null && !key.trim().isEmpty()) {
                key = key.trim();
                ds = sbo.Tim(key);
                request.setAttribute("txttk", key);
            } else {
                ds = sbo.getSach();
            }

            request.setAttribute("dssach", ds);
            request.getRequestDispatcher("tc.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("loi", "Không thể tải dữ liệu sách: " + e.getMessage());
            request.setAttribute("dssach", new ArrayList<sach>());
            request.getRequestDispatcher("tc.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
