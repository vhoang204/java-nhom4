<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="khachhang.khachhang" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>BookStore - Khách hàng</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css" rel="stylesheet">
</head>
<body>

<%@ include file="adminSidebar.jsp" %>

<main class="admin-main">
  <div class="d-flex flex-wrap justify-content-between align-items-center gap-2 mb-4">
    <div>
      <h2 class="fw-bold mb-1" style="font-size: 1.65rem;">Quản lý khách hàng</h2>
      <p class="text-muted mb-0">Danh sách tài khoản khách hàng và lịch sử đặt mua</p>
    </div>
    <%
      String tuKhoa = (String) request.getAttribute("txttk");
      if (tuKhoa == null) tuKhoa = "";
    %>
    <form action="adminKhachHangController" method="get" class="d-flex gap-2">
      <input type="search" class="form-control form-control-sm" name="txttk"
             value="<%= escHtml(tuKhoa) %>" placeholder="Tìm họ tên, SĐT, email...">
      <button type="submit" class="btn btn-primary btn-sm px-3">Tìm</button>
    </form>
  </div>

  <%
    String loi = (String) request.getAttribute("loi");
    if (loi != null) {
  %>
    <div class="alert alert-danger"><%= escHtml(loi) %></div>
  <% } %>

  <div class="dash-card overflow-hidden">
    <div class="table-responsive">
      <table class="table dash-table table-hover">
        <thead>
          <tr>
            <th>Mã KH</th>
            <th>Họ tên</th>
            <th>Tên đăng nhập</th>
            <th>Số điện thoại</th>
            <th>Email</th>
            <th>Địa chỉ</th>
            <th class="text-center">Số đơn hàng</th>
          </tr>
        </thead>
        <tbody>
          <%
            ArrayList<khachhang> dskh = (ArrayList<khachhang>) request.getAttribute("dskh");
            if (dskh != null && !dskh.isEmpty()) {
              for (khachhang k : dskh) {
                if (k == null) continue;
          %>
            <tr>
              <td class="fw-bold text-primary">#<%= k.getMakh() %></td>
              <td class="fw-semibold"><%= escHtml(k.getHoten()) %></td>
              <td><span class="badge bg-light text-dark border"><%= escHtml(k.getTendn()) %></span></td>
              <td><%= escHtml(k.getSodt() != null && !k.getSodt().isEmpty() ? k.getSodt() : "—") %></td>
              <td><%= escHtml(k.getEmail() != null && !k.getEmail().isEmpty() ? k.getEmail() : "—") %></td>
              <td class="text-muted"><%= escHtml(k.getDiachi() != null && !k.getDiachi().isEmpty() ? k.getDiachi() : "—") %></td>
              <td class="text-center">
                <span class="pill-done"><%= k.getSoDonHang() %> đơn</span>
              </td>
            </tr>
          <%
              }
            } else {
          %>
            <tr>
              <td colspan="7" class="text-center text-muted py-4">Không tìm thấy khách hàng phù hợp.</td>
            </tr>
          <% } %>
        </tbody>
      </table>
    </div>
  </div>
</main>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
