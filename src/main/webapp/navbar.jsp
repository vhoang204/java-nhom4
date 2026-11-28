<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.util.Locale" %>
<%@ page import="khachhang.khachhang" %>
<%@ page import="giohang.giohangbo" %>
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
    khachhang navKh = (khachhang) session.getAttribute("un");
    giohangbo navGh = (giohangbo) session.getAttribute("gh");
    long navSoLuong = navGh == null ? 0L : navGh.tongSoLuong();
    String navTuKhoa = request.getAttribute("txttk") != null
            ? (String) request.getAttribute("txttk")
            : request.getParameter("txttk");
    if (navTuKhoa == null) {
        navTuKhoa = "";
    }
%>
<nav class="navbar navbar-expand-lg navbar-dark bg-primary shadow-sm mb-4">
  <div class="container">
    <a class="navbar-brand fw-bold" href="tcController">Nhà Sách Nhóm 4</a>
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#mainNavbar"
            aria-controls="mainNavbar" aria-expanded="false" aria-label="Toggle navigation">
      <span class="navbar-toggler-icon"></span>
    </button>
    <div class="collapse navbar-collapse" id="mainNavbar">
      <ul class="navbar-nav me-auto mb-2 mb-lg-0">
        <li class="nav-item">
          <a class="nav-link" href="tcController">Trang chủ</a>
        </li>
        <li class="nav-item">
          <a class="nav-link" href="giohangController?action=xem">
            Giỏ hàng
            <span class="badge bg-warning text-dark ms-1"><%= navSoLuong %></span>
          </a>
        </li>
        <li class="nav-item">
          <a class="nav-link" href="thanhtoanController">Thanh toán</a>
        </li>
        <li class="nav-item">
          <a class="nav-link" href="lichsuController">Lịch sử mua hàng</a>
        </li>
        <li class="nav-item">
          <a class="nav-link text-light opacity-75" href="adminDangNhapController">Quản trị</a>
        </li>
      </ul>

      <form class="d-flex me-lg-3 mb-2 mb-lg-0" action="tcController" method="get" role="search">
        <input class="form-control form-control-sm me-2" type="search" name="txttk"
               value="<%= escHtml(navTuKhoa) %>" placeholder="Tìm tên sách, tác giả..." aria-label="Tìm kiếm">
        <button class="btn btn-light btn-sm text-primary fw-semibold" type="submit">Tìm</button>
      </form>

      <ul class="navbar-nav ms-auto mb-2 mb-lg-0 align-items-lg-center">
        <% if (navKh == null) { %>
          <li class="nav-item me-lg-2 mb-1 mb-lg-0">
            <a class="btn btn-outline-light btn-sm" href="dangnhapController">Đăng nhập</a>
          </li>
          <li class="nav-item">
            <a class="btn btn-warning btn-sm fw-semibold text-dark" href="dangkyController">Đăng ký</a>
          </li>
        <% } else { %>
          <li class="nav-item me-lg-3">
            <span class="navbar-text text-white fw-semibold">
              Xin chào: <%= escHtml(navKh.getHoten() != null && !navKh.getHoten().trim().isEmpty() ? navKh.getHoten() : navKh.getTendn()) %>
            </span>
          </li>
          <li class="nav-item">
            <a class="btn btn-outline-light btn-sm" href="dangxuatController">Đăng xuất</a>
          </li>
        <% } %>
      </ul>
    </div>
  </div>
</nav>
