<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="giohang.giohang" %>
<%@ page import="giohang.giohangbo" %>
<%@ page import="khachhang.khachhang" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Xác nhận thanh toán - Nhà Sách Nhóm 4</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<%@ include file="navbar.jsp" %>

<div class="container pb-5">
  <h3 class="fw-bold mb-4">Xác nhận đặt hàng &amp; Thanh toán</h3>

  <%
    String loi = (String) request.getAttribute("loi");
    if (loi != null) {
  %>
    <div class="alert alert-danger"><%= escHtml(loi) %></div>
  <% } %>

  <%
    khachhang kh = (khachhang) session.getAttribute("un");
    giohangbo gh = (giohangbo) session.getAttribute("gh");
    if (kh != null && gh != null && !gh.rong()) {
      long tongTien = gh.tong();
  %>
    <div class="row g-4">
      <div class="col-lg-4">
        <div class="card shadow-sm border-0">
          <div class="card-header bg-primary text-white fw-semibold">
            Thông tin khách hàng
          </div>
          <div class="card-body">
            <p class="mb-2"><strong>Họ tên:</strong> <%= escHtml(kh.getHoten()) %></p>
            <p class="mb-2"><strong>Địa chỉ:</strong> <%= escHtml(kh.getDiachi() != null ? kh.getDiachi() : "Chưa cập nhật") %></p>
            <p class="mb-2"><strong>Số điện thoại:</strong> <%= escHtml(kh.getSodt() != null ? kh.getSodt() : "Chưa cập nhật") %></p>
            <p class="mb-0"><strong>Email:</strong> <%= escHtml(kh.getEmail() != null ? kh.getEmail() : "Chưa cập nhật") %></p>
          </div>
        </div>
      </div>

      <div class="col-lg-8">
        <div class="card shadow-sm border-0">
          <div class="card-header bg-white fw-semibold">
            Chi tiết đơn hàng (<%= gh.tongSoLuong() %> cuốn sách)
          </div>
          <div class="card-body p-0">
            <div class="table-responsive">
              <table class="table align-middle mb-0">
                <thead class="table-light">
                  <tr>
                    <th>Mã sách</th>
                    <th>Tên sách</th>
                    <th class="text-end">Đơn giá</th>
                    <th class="text-center">SL</th>
                    <th class="text-end">Thành tiền</th>
                  </tr>
                </thead>
                <tbody>
                  <% for (giohang h : gh.getDs()) { if (h == null) continue; %>
                    <tr>
                      <td><%= escHtml(h.getMahang()) %></td>
                      <td><%= escHtml(h.getTenhang()) %></td>
                      <td class="text-end"><%= formatTien(h.getGia()) %></td>
                      <td class="text-center"><%= h.getSoluong() %></td>
                      <td class="text-end fw-semibold"><%= formatTien(h.getThanhtien()) %></td>
                    </tr>
                  <% } %>
                </tbody>
                <tfoot class="table-light">
                  <tr>
                    <td colspan="4" class="text-end fw-bold fs-5">Tổng thanh toán:</td>
                    <td class="text-end fw-bold fs-5 text-danger"><%= formatTien(tongTien) %></td>
                  </tr>
                </tfoot>
              </table>
            </div>
          </div>
          <div class="card-footer bg-white d-flex justify-content-between">
            <a href="giohangController?action=xem" class="btn btn-outline-secondary">Quay lại giỏ hàng</a>
            <form action="thanhtoanController" method="post">
              <button type="submit" class="btn btn-success fw-semibold">Xác nhận đặt mua</button>
            </form>
          </div>
        </div>
      </div>
    </div>
  <% } else { %>
    <div class="alert alert-info">
      Không có dữ liệu đơn hàng. <a href="tcController" class="alert-link">Quay lại trang chủ</a>.
    </div>
  <% } %>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
