package Controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import khachhang.khachhangbo;

@WebServlet("/dangkyController")
public class dangkyController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public dangkyController() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        request.getRequestDispatcher("dangky.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        String hoten = request.getParameter("txthoten");
        String diachi = request.getParameter("txtdiachi");
        String sodt = request.getParameter("txtsodt");
        String email = request.getParameter("txtemail");
        String tendn = request.getParameter("txtun");
        String pass = request.getParameter("txtpass");
        String pass2 = request.getParameter("txtpass2");

        if (hoten == null || tendn == null || pass == null || pass2 == null
                || hoten.trim().isEmpty() || tendn.trim().isEmpty() || pass.isEmpty()) {
            request.setAttribute("loi", "Vui lòng nhập đầy đủ họ tên, tên đăng nhập và mật khẩu!");
            request.getRequestDispatcher("dangky.jsp").forward(request, response);
            return;
        }

        if (!pass.equals(pass2)) {
            request.setAttribute("loi", "Mật khẩu xác nhận không khớp!");
            request.getRequestDispatcher("dangky.jsp").forward(request, response);
            return;
        }

        try {
            khachhangbo khbo = new khachhangbo();
            // khachhangbo.Them tự động mã hóa mật khẩu bằng MaHoa, truyền mật khẩu gốc
            int kq = khbo.Them(
                    null,
                    hoten.trim(),
                    diachi == null ? "" : diachi.trim(),
                    sodt == null ? "" : sodt.trim(),
                    email == null ? "" : email.trim(),
                    tendn.trim(),
                    pass);

            if (kq == -1) {
                request.setAttribute("loi", "Tên đăng nhập \"" + tendn.trim() + "\" đã tồn tại! Vui lòng chọn tên khác.");
                request.getRequestDispatcher("dangky.jsp").forward(request, response);
                return;
            }

            if (kq > 0) {
                response.sendRedirect("dangnhapController?dk=1");
            } else {
                request.setAttribute("loi", "Đăng ký thất bại! Không thêm được tài khoản.");
                request.getRequestDispatcher("dangky.jsp").forward(request, response);
            }

        } catch (IllegalArgumentException e) {
            request.setAttribute("loi", e.getMessage());
            request.getRequestDispatcher("dangky.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("loi", "Lỗi hệ thống khi đăng ký: " + e.getMessage());
            request.getRequestDispatcher("dangky.jsp").forward(request, response);
        }
    }
}
