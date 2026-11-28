<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Đăng nhập - Nhà Sách Nhóm 4</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<%@ include file="navbar.jsp" %>

<div class="container py-4">
  <div class="row justify-content-center">
    <div class="col-md-5 col-lg-4">
      <div class="card shadow-sm border-0">
        <div class="card-body p-4">
          <h4 class="card-title text-center fw-bold mb-4 text-primary">Đăng nhập khách hàng</h4>

          <%
            String thongbao = (String) request.getAttribute("thongbao");
            String loi = (String) request.getAttribute("loi");
            String unVal = request.getParameter("txtun");
          %>
          <% if (thongbao != null) { %>
            <div class="alert alert-success"><%= escHtml(thongbao) %></div>
          <% } %>
          <% if (loi != null) { %>
            <div class="alert alert-danger"><%= escHtml(loi) %></div>
          <% } %>

          <form action="dangnhapController" method="post">
            <div class="mb-3">
              <label for="txtun" class="form-label">Tên đăng nhập</label>
              <input type="text" class="form-control" id="txtun" name="txtun" required
                     value="<%= escHtml(unVal == null ? "" : unVal) %>">
            </div>
            <div class="mb-3">
              <label for="txtpass" class="form-label">Mật khẩu</label>
              <input type="password" class="form-control" id="txtpass" name="txtpass" required>
            </div>
            <div class="d-grid mb-3">
              <button type="submit" class="btn btn-primary fw-semibold">Đăng nhập</button>
            </div>
          </form>

          <div class="text-center small">
            Chưa có tài khoản? <a href="dangkyController">Đăng ký ngay</a>
          </div>
        </div>
      </div>
    </div>
  </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
