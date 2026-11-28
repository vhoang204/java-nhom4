package Controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import giohang.giohang;
import giohang.giohangbo;
import sach.sach;
import sach.sachbo;

@WebServlet("/giohangController")
public class giohangController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        HttpSession session = request.getSession();
        giohangbo gh = (giohangbo) session.getAttribute("gh");
        if (gh == null) {
            gh = new giohangbo();
        }

        String action = request.getParameter("action");

        try {
            if ("xem".equals(action)) {
                session.setAttribute("gh", gh);
                request.getRequestDispatcher("giohang.jsp").forward(request, response);
                return;
            }

            if ("xoa".equals(action)) {
                String masach = request.getParameter("ms");
                if (masach != null && !masach.trim().isEmpty()) {
                    gh.xoa(masach.trim());
                }
                session.setAttribute("gh", gh);
                response.sendRedirect("giohangController?action=xem");
                return;
            }

            if ("xoahet".equals(action) || "xoatatca".equals(action)) {
                gh.xoaTatCa();
                session.setAttribute("gh", gh);
                response.sendRedirect("giohangController?action=xem");
                return;
            }

            if ("capnhat".equals(action)) {
                String masach = request.getParameter("ms");
                String slStr = request.getParameter("sl");
                if (masach != null && !masach.trim().isEmpty() && slStr != null) {
                    try {
                        long sl = Long.parseLong(slStr.trim());
                        gh.capNhat(masach.trim(), sl);
                    } catch (NumberFormatException ignore) {
                    }
                }
                session.setAttribute("gh", gh);
                response.sendRedirect("giohangController?action=xem");
                return;
            }

            if ("capnhattatca".equals(action)) {
                ArrayList<giohang> copy = new ArrayList<giohang>(gh.getDs());
                for (giohang h : copy) {
                    String slStr = request.getParameter("sl_" + h.getMahang());
                    if (slStr != null) {
                        try {
                            long sl = Long.parseLong(slStr.trim());
                            gh.capNhat(h.getMahang(), sl);
                        } catch (NumberFormatException ignore) {
                        }
                    }
                }
                session.setAttribute("gh", gh);
                response.sendRedirect("giohangController?action=xem");
                return;
            }

            if ("xoadachon".equals(action)) {
                String[] dsChon = request.getParameterValues("ck");
                if (dsChon != null) {
                    for (String ms : dsChon) {
                        if (ms != null && !ms.trim().isEmpty()) {
                            gh.xoa(ms.trim());
                        }
                    }
                }
                session.setAttribute("gh", gh);
                response.sendRedirect("giohangController?action=xem");
                return;
            }

            // Mặc định: thêm sách vào giỏ và chuyển sang trang giỏ hàng
            String masach = request.getParameter("ms");
            if (masach != null && !masach.trim().isEmpty()) {
                masach = masach.trim();
                long sl = 1L;
                String slStr = request.getParameter("sl");
                if (slStr != null && !slStr.trim().isEmpty()) {
                    try {
                        sl = Long.parseLong(slStr.trim());
                        if (sl <= 0) {
                            sl = 1L;
                        }
                    } catch (NumberFormatException ignore) {
                        sl = 1L;
                    }
                }

                sachbo sbo = new sachbo();
                sach s = sbo.getTheoMa(masach);
                if (s != null) {
                    gh.Them(s.getMasach(), s.getTensach(), s.getGia(), sl);
                } else {
                    String tensach = request.getParameter("ts");
                    String giaStr = request.getParameter("gia");
                    if (tensach != null && giaStr != null) {
                        try {
                            long gia = Long.parseLong(giaStr.trim());
                            gh.Them(masach, tensach.trim(), gia, sl);
                        } catch (NumberFormatException ignore) {
                        }
                    }
                }
            }

            session.setAttribute("gh", gh);
            response.sendRedirect("giohangController?action=xem");

        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("gh", gh);
            response.sendRedirect("giohangController?action=xem");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
