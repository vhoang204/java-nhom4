<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="hoadon.hoadon" %>
<%@ page import="hoadon.chitiethoadon" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>BookStore - Quản lý đơn hàng</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css" rel="stylesheet">
</head>
<body>

<%@ include file="adminSidebar.jsp" %>

<main class="admin-main">
  <div class="d-flex flex-wrap justify-content-between align-items-center gap-2 mb-4">
    <div>
      <h2 class="fw-bold mb-1" style="font-size: 1.65rem;">Quản lý đơn hàng</h2>
      <p class="text-muted mb-0">Theo dõi chi tiết và xác nhận thanh toán đơn hàng</p>
    </div>
    <%
      String tt = (String) request.getAttribute("trangthai");
      if (tt == null) tt = "all";
    %>
    <div class="btn-group bg-white p-1 rounded-3 shadow-sm">
      <a href="adminDonHangController?trangthai=all"
         class="btn btn-sm <%= "all".equals(tt) ? "btn-dark" : "btn-light" %>">Tất cả</a>
      <a href="adminDonHangController?trangthai=chuaduyet"
         class="btn btn-sm <%= "chuaduyet".equals(tt) ? "btn-warning" : "btn-light" %>">Chờ xử lý</a>
      <a href="adminDonHangController?trangthai=daduyet"
         class="btn btn-sm <%= "daduyet".equals(tt) ? "btn-success" : "btn-light" %>">Hoàn thành</a>
    </div>
  </div>

  <%
    String thongbao = (String) request.getAttribute("thongbao");
    String loi = (String) request.getAttribute("loi");
    if (thongbao != null) {
  %>
    <div class="alert alert-success"><%= escHtml(thongbao) %></div>
  <% } %>
  <% if (loi != null) { %>
    <div class="alert alert-danger"><%= escHtml(loi) %></div>
  <% } %>

  <%
    ArrayList<hoadon> dshoadon = (ArrayList<hoadon>) request.getAttribute("dshoadon");
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    if (dshoadon != null && !dshoadon.isEmpty()) {
      for (hoadon hd : dshoadon) {
        if (hd == null) continue;
        String maDh = String.format("DH%03d", hd.getMahoadon());
  %>
    <div class="dash-card overflow-hidden mb-4">
      <div class="p-3 px-4 bg-white border-bottom d-flex flex-wrap justify-content-between align-items-center gap-2">
        <div>
          <span class="fw-bold text-primary me-2"><%= maDh %> (#<%= hd.getMahoadon() %>)</span>
          <span class="fw-semibold"><%= escHtml(hd.getTenkh() != null ? hd.getTenkh() : "Mã KH #" + hd.getMakh()) %></span>
          <span class="text-muted small ms-2">
            <i class="fa-regular fa-clock me-1"></i><%= hd.getNgaymua() != null ? sdf.format(hd.getNgaymua()) : "N/A" %>
          </span>
        </div>
        <div class="d-flex align-items-center gap-2">
          <% if (hd.isDamua()) { %>
            <span class="pill-done">Hoàn thành</span>
          <% } else { %>
            <span class="pill-pending">Chờ xử lý</span>
            <form action="adminDonHangController" method="post" class="d-inline"
                  onsubmit="return confirm('Xác nhận đã thanh toán cho đơn hàng <%= maDh %>?');">
              <input type="hidden" name="action" value="xacnhan">
              <input type="hidden" name="mahd" value="<%= hd.getMahoadon() %>">
              <input type="hidden" name="trangthai" value="<%= escHtml(tt) %>">
              <button type="submit" class="btn btn-success btn-sm fw-semibold">
                <i class="fa-solid fa-check me-1"></i>Xác nhận thanh toán
              </button>
            </form>
          <% } %>
        </div>
      </div>
      <div class="table-responsive">
        <table class="table dash-table">
          <thead>
            <tr>
              <th>Mã sách</th>
              <th>Tên sách</th>
              <th class="text-end">Đơn giá</th>
              <th class="text-center">Số lượng</th>
              <th class="text-end">Thành tiền</th>
            </tr>
          </thead>
          <tbody>
            <%
              for (chitiethoadon ct : hd.getDs()) {
                if (ct == null) continue;
            %>
              <tr>
                <td class="text-muted"><%= escHtml(ct.getMasach()) %></td>
                <td class="fw-semibold"><%= escHtml(ct.getTensach()) %></td>
                <td class="text-end"><%= formatTien(ct.getGia()) %></td>
                <td class="text-center"><%= ct.getSoluongmua() %></td>
                <td class="text-end fw-semibold"><%= formatTien(ct.getThanhtien()) %></td>
              </tr>
            <% } %>
          </tbody>
          <tfoot>
            <tr style="background-color: #f9fafb;">
              <td colspan="4" class="text-end fw-bold">Tổng tiền đơn hàng:</td>
              <td class="text-end fw-bold text-primary fs-6"><%= formatTien(hd.getTongtien()) %></td>
            </tr>
          </tfoot>
        </table>
      </div>
    </div>
  <%
      }
    } else {
  %>
    <div class="dash-card p-5 text-center text-muted">
      Không có đơn hàng nào phù hợp bộ lọc.
    </div>
  <% } %>
</main>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
