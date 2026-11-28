<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.net.URLEncoder" %>
<%@ page import="giohang.giohang" %>
<%@ page import="giohang.giohangbo" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Giỏ hàng - Nhà Sách Nhóm 4</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<%@ include file="navbar.jsp" %>

<div class="container pb-5">
  <div class="d-flex justify-content-between align-items-center mb-3">
    <h3 class="fw-bold mb-0">Giỏ hàng của bạn</h3>
    <a href="tcController" class="btn btn-outline-primary btn-sm">Tiếp tục mua sách</a>
  </div>

  <%
    giohangbo gh = (giohangbo) session.getAttribute("gh");
    if (gh != null && !gh.rong()) {
      long tongTien = gh.tong();
  %>
    <div class="card shadow-sm border-0">
      <div class="card-body p-0">
        <div class="table-responsive">
          <table class="table table-hover align-middle mb-0">
            <thead class="table-light">
              <tr>
                <th class="text-center">STT</th>
                <th>Mã sách</th>
                <th>Tên sách</th>
                <th class="text-end">Đơn giá</th>
                <th class="text-center" style="width: 210px;">Số lượng</th>
                <th class="text-end">Thành tiền</th>
                <th class="text-center">Thao tác</th>
              </tr>
            </thead>
            <tbody>
              <%
                int stt = 1;
                for (giohang h : gh.getDs()) {
                  if (h == null) continue;
                  String msUrl = URLEncoder.encode(h.getMahang(), "UTF-8");
              %>
                <tr>
                  <td class="text-center"><%= stt++ %></td>
                  <td><span class="badge bg-secondary"><%= escHtml(h.getMahang()) %></span></td>
                  <td class="fw-semibold"><%= escHtml(h.getTenhang()) %></td>
                  <td class="text-end"><%= formatTien(h.getGia()) %></td>
                  <td class="text-center">
                    <form action="giohangController" method="post" class="d-flex justify-content-center gap-1">
                      <input type="hidden" name="action" value="capnhat">
                      <input type="hidden" name="ms" value="<%= escHtml(h.getMahang()) %>">
                      <input type="number" name="sl" min="1" value="<%= h.getSoluong() %>"
                             class="form-control form-control-sm text-center" style="width: 75px;">
                      <button type="submit" class="btn btn-outline-primary btn-sm">Cập nhật</button>
                    </form>
                  </td>
                  <td class="text-end fw-bold text-danger"><%= formatTien(h.getThanhtien()) %></td>
                  <td class="text-center">
                    <a href="giohangController?action=xoa&ms=<%= msUrl %>"
                       class="btn btn-outline-danger btn-sm">
                      Xóa
                    </a>
                  </td>
                </tr>
              <% } %>
            </tbody>
            <tfoot class="table-light">
              <tr>
                <td colspan="5" class="text-end fw-bold fs-5">Tổng cộng (<%= gh.tongSoLuong() %> cuốn):</td>
                <td class="text-end fw-bold fs-5 text-danger"><%= formatTien(tongTien) %></td>
                <td></td>
              </tr>
            </tfoot>
          </table>
        </div>
      </div>
    </div>

    <div class="d-flex flex-wrap justify-content-between align-items-center gap-2 mt-4">
      <a href="giohangController?action=xoahet"
         class="btn btn-outline-danger"
         onclick="return confirm('Bạn có chắc muốn xóa toàn bộ giỏ hàng?');">
        Xóa toàn bộ giỏ hàng
      </a>
      <a href="thanhtoanController" class="btn btn-success btn-lg fw-semibold">
        Tiến hành thanh toán
      </a>
    </div>
  <% } else { %>
    <div class="card shadow-sm border-0">
      <div class="card-body text-center py-5">
        <p class="text-muted fs-5 mb-3">Giỏ hàng của bạn đang trống.</p>
        <a href="tcController" class="btn btn-primary">Chọn mua sách ngay</a>
      </div>
    </div>
  <% } %>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
