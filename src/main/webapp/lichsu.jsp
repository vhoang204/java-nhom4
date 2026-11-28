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
  <title>Lịch sử mua hàng - Nhà Sách Nhóm 4</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<%@ include file="navbar.jsp" %>

<div class="container pb-5">
  <div class="d-flex justify-content-between align-items-center mb-4">
    <h3 class="fw-bold mb-0">Lịch sử mua hàng</h3>
    <a href="tcController" class="btn btn-outline-primary btn-sm">Tiếp tục mua sách</a>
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
  %>
    <div class="card shadow-sm border-0 mb-4">
      <div class="card-header bg-white d-flex flex-wrap justify-content-between align-items-center gap-2">
        <div>
          <span class="fw-bold text-primary">Hóa đơn #<%= hd.getMahoadon() %></span>
          <span class="text-muted ms-2 small">
            Ngày mua: <%= hd.getNgaymua() != null ? sdf.format(hd.getNgaymua()) : "N/A" %>
          </span>
        </div>
        <div>
          <% if (hd.isDamua()) { %>
            <span class="badge bg-success">Đã thanh toán</span>
          <% } else { %>
            <span class="badge bg-warning text-dark">Chưa thanh toán</span>
          <% } %>
        </div>
      </div>
      <div class="card-body p-0">
        <div class="table-responsive">
          <table class="table table-sm align-middle mb-0">
            <thead class="table-light">
              <tr>
                <th class="ps-3">Mã sách</th>
                <th>Tên sách</th>
                <th class="text-end">Đơn giá</th>
                <th class="text-center">Số lượng</th>
                <th class="text-end pe-3">Thành tiền</th>
              </tr>
            </thead>
            <tbody>
              <%
                for (chitiethoadon ct : hd.getDs()) {
                  if (ct == null) continue;
              %>
                <tr>
                  <td class="ps-3"><%= escHtml(ct.getMasach()) %></td>
                  <td><%= escHtml(ct.getTensach()) %></td>
                  <td class="text-end"><%= formatTien(ct.getGia()) %></td>
                  <td class="text-center"><%= ct.getSoluongmua() %></td>
                  <td class="text-end pe-3 fw-semibold"><%= formatTien(ct.getThanhtien()) %></td>
                </tr>
              <% } %>
            </tbody>
            <tfoot class="table-light">
              <tr>
                <td colspan="4" class="text-end fw-bold">Tổng tiền hóa đơn:</td>
                <td class="text-end pe-3 fw-bold text-danger"><%= formatTien(hd.getTongtien()) %></td>
              </tr>
            </tfoot>
          </table>
        </div>
      </div>
    </div>
  <%
      }
    } else {
  %>
    <div class="card shadow-sm border-0">
      <div class="card-body text-center py-5">
        <p class="text-muted fs-5 mb-3">Bạn chưa có hóa đơn mua hàng nào.</p>
        <a href="tcController" class="btn btn-primary">Mua sắm ngay</a>
      </div>
    </div>
  <% } %>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
