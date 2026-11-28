<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.util.Locale" %>
<%@ page import="quantri.quantri" %>
<%!
    private static String escHtml(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }

    private static String formatTien(Long val) {
        long v = val == null ? 0L : val.longValue();
        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));
        return nf.format(v) + " VNĐ";
    }
%>
<%
    quantri navAdmin = (quantri) session.getAttribute("admin");
%>
<nav class="navbar navbar-expand-lg navbar-dark bg-dark shadow-sm mb-4">
  <div class="container">
    <a class="navbar-brand fw-bold text-warning" href="adminDonHangController">Quản Trị Nhà Sách</a>
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#adminNavbar"
            aria-controls="adminNavbar" aria-expanded="false" aria-label="Toggle navigation">
      <span class="navbar-toggler-icon"></span>
    </button>
    <div class="collapse navbar-collapse" id="adminNavbar">
      <ul class="navbar-nav me-auto mb-2 mb-lg-0">
        <li class="nav-item">
          <a class="nav-link" href="adminDonHangController">Đơn hàng</a>
        </li>
        <li class="nav-item">
          <a class="nav-link" href="adminLoaiController">Loại sách</a>
        </li>
        <li class="nav-item">
          <a class="nav-link" href="adminSachController">Quản lý sách</a>
        </li>
        <li class="nav-item">
          <a class="nav-link text-info" href="tcController">Xem trang khách</a>
        </li>
      </ul>
      <ul class="navbar-nav ms-auto align-items-lg-center">
        <% if (navAdmin != null) { %>
          <li class="nav-item me-lg-3">
            <span class="navbar-text text-light">
              Admin: <strong><%= escHtml(navAdmin.getTendangnhap()) %></strong>
            </span>
          </li>
          <li class="nav-item">
            <a class="btn btn-outline-warning btn-sm" href="adminDangNhapController?action=dangxuat">Đăng xuất</a>
          </li>
        <% } %>
      </ul>
    </div>
  </div>
</nav>
