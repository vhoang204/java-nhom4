<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String escUn = request.getParameter("txtun");
    if (escUn == null) escUn = "";
    escUn = escUn.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                 .replace("\"", "&quot;").replace("'", "&#39;");
    String loi = (String) request.getAttribute("loi");
    if (loi != null) {
        loi = loi.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                 .replace("\"", "&quot;").replace("'", "&#39;");
    }
%>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>BookStore Admin - Đăng nhập</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css" rel="stylesheet">
  <style>
    body {
      min-height: 100vh;
      background: linear-gradient(135deg, #111827 0%, #1e293b 100%);
      display: flex;
      align-items: center;
      justify-content: center;
      padding: 20px;
      font-family: 'Segoe UI', system-ui, -apple-system, Roboto, sans-serif;
    }
    .login-card {
      width: 100%;
      max-width: 420px;
      background: #ffffff;
      border-radius: 16px;
      box-shadow: 0 20px 40px rgba(0, 0, 0, 0.3);
      padding: 36px 32px;
    }
  </style>
</head>
<body>

<div class="login-card">
  <div class="text-center mb-4">
    <div class="d-inline-flex align-items-center justify-content-center rounded-circle mb-3"
         style="width: 56px; height: 56px; background-color: #111827; color: #38bdf8;">
      <i class="fa-solid fa-book-open fs-4"></i>
    </div>
    <h4 class="fw-bold mb-1" style="color: #111827;">BOOKSTORE ADMIN</h4>
    <p class="text-muted small mb-0">Đăng nhập hệ thống quản trị cửa hàng sách</p>
  </div>

  <% if (loi != null) { %>
    <div class="alert alert-danger small"><%= loi %></div>
  <% } %>

  <form action="adminDangNhapController" method="post">
    <div class="mb-3">
      <label for="txtun" class="form-label fw-semibold small">Tên đăng nhập</label>
      <div class="input-group">
        <span class="input-group-text bg-light"><i class="fa-solid fa-user text-muted"></i></span>
        <input type="text" class="form-control" id="txtun" name="txtun" required
               value="<%= escUn %>" placeholder="Nhập tài khoản quản trị">
      </div>
    </div>
    <div class="mb-4">
      <label for="txtpass" class="form-label fw-semibold small">Mật khẩu</label>
      <div class="input-group">
        <span class="input-group-text bg-light"><i class="fa-solid fa-lock text-muted"></i></span>
        <input type="password" class="form-control" id="txtpass" name="txtpass" required
               placeholder="Nhập mật khẩu">
      </div>
    </div>
    <div class="d-grid mb-3">
      <button type="submit" class="btn btn-primary fw-semibold py-2" style="background-color: #0284c7; border: none;">
        Đăng nhập Dashboard
      </button>
    </div>
  </form>

  <div class="text-center small">
    <a href="tcController" class="text-decoration-none text-muted">
      <i class="fa-solid fa-arrow-left me-1"></i>Quay về trang bán hàng
    </a>
  </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
