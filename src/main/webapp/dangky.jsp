<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Đăng ký tài khoản - Nhà Sách Nhóm 4</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<%@ include file="navbar.jsp" %>

<div class="container py-4">
  <div class="row justify-content-center">
    <div class="col-md-6 col-lg-5">
      <div class="card shadow-sm border-0">
        <div class="card-body p-4">
          <h4 class="card-title text-center fw-bold mb-4 text-primary">Đăng ký tài khoản</h4>

          <%
            String loi = (String) request.getAttribute("loi");
            if (loi != null) {
          %>
            <div class="alert alert-danger"><%= escHtml(loi) %></div>
          <% } %>

          <form action="dangkyController" method="post">
            <div class="mb-3">
              <label for="txthoten" class="form-label">Họ và tên <span class="text-danger">*</span></label>
              <input type="text" class="form-control" id="txthoten" name="txthoten" maxlength="50" required
                     value="<%= escHtml(request.getParameter("txthoten")) %>">
            </div>
            <div class="mb-3">
              <label for="txtdiachi" class="form-label">Địa chỉ</label>
              <input type="text" class="form-control" id="txtdiachi" name="txtdiachi" maxlength="50"
                     value="<%= escHtml(request.getParameter("txtdiachi")) %>">
            </div>
            <div class="row">
              <div class="col-md-6 mb-3">
                <label for="txtsodt" class="form-label">Số điện thoại</label>
                <input type="text" class="form-control" id="txtsodt" name="txtsodt" maxlength="50"
                       value="<%= escHtml(request.getParameter("txtsodt")) %>">
              </div>
              <div class="col-md-6 mb-3">
                <label for="txtemail" class="form-label">Email</label>
                <input type="email" class="form-control" id="txtemail" name="txtemail" maxlength="50"
                       value="<%= escHtml(request.getParameter("txtemail")) %>">
              </div>
            </div>
            <div class="mb-3">
              <label for="txtun" class="form-label">Tên đăng nhập <span class="text-danger">*</span></label>
              <input type="text" class="form-control" id="txtun" name="txtun" maxlength="50" required
                     value="<%= escHtml(request.getParameter("txtun")) %>">
            </div>
            <div class="mb-3">
              <label for="txtpass" class="form-label">Mật khẩu <span class="text-danger">*</span></label>
              <input type="password" class="form-control" id="txtpass" name="txtpass" required>
            </div>
            <div class="mb-3">
              <label for="txtpass2" class="form-label">Nhập lại mật khẩu <span class="text-danger">*</span></label>
              <input type="password" class="form-control" id="txtpass2" name="txtpass2" required>
            </div>
            <div class="d-grid mb-3">
              <button type="submit" class="btn btn-success fw-semibold">Đăng ký</button>
            </div>
          </form>

          <div class="text-center small">
            Đã có tài khoản? <a href="dangnhapController">Đăng nhập ngay</a>
          </div>
        </div>
      </div>
    </div>
  </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
