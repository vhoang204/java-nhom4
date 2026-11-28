
package Controller;

import java.io.IOException;
import java.net.URLEncoder;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/test")
public class test extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public test() {
        super();
    }

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String bankId = "VCB";
        String accountNo = "0123456789";
        String accountName = "NGUYEN VAN A";
        int amount = 150000;
        String addInfo = "Thanh toan don hang 123";

        String qrUrl = "https://img.vietqr.io/image/"
                + bankId + "-" + accountNo + "-compact2.png"
                + "?amount=" + amount
                + "&addInfo=" + URLEncoder.encode(addInfo, "UTF-8")
                + "&accountName=" + URLEncoder.encode(accountName, "UTF-8");

        request.setAttribute("qr", qrUrl);

        request.getRequestDispatcher("thanhtoan.jsp")
                .forward(request, response);
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}
