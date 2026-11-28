<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.net.URLEncoder" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="sach.sach" %>
<%@ page import="loai.loai" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Trang chủ - Nhà Sách Nhóm 4</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <style>
    body { background-color: #f8f9fa; }
    .book-img { height: 220px; object-fit: contain; background: #fff; padding: 10px; }
    .book-title { display: -webkit-box; -webkit-line-clamp: 2; -webkit-box-orient: vertical; overflow: hidden; min-height: 3rem; }
  </style>
</head>
<body>

<%@ include file="navbar.jsp" %>

<div class="container pb-5">
  <%
    String loi = (String) request.getAttribute("loi");
    if (loi != null) {
  %>
    <div class="alert alert-danger"><%= escHtml(loi) %></div>
  <% } %>

  <div class="row g-4">
    <!-- DANH MỤC LOẠI SÁCH -->
    <div class="col-lg-3">
      <div class="card shadow-sm border-0">
        <div class="card-header bg-primary text-white fw-semibold">
          Danh mục loại sách
        </div>
        <div class="list-group list-group-flush">
          <%
            String mlSelected = (String) request.getAttribute("mlSelected");
            ArrayList<loai> dsloai = (ArrayList<loai>) request.getAttribute("dsloai");
          %>
          <a href="tcController"
             class="list-group-item list-group-item-action <%= (mlSelected == null || mlSelected.isEmpty()) ? "active" : "" %>">
            Tất cả sách
          </a>
          <%
            if (dsloai != null) {
              for (loai l : dsloai) {
                if (l == null || l.getMaloai() == null) continue;
                boolean dangChon = l.getMaloai().equals(mlSelected);
                String maUrl = URLEncoder.encode(l.getMaloai(), "UTF-8");
          %>
            <a href="tcController?ml=<%= maUrl %>"
               class="list-group-item list-group-item-action <%= dangChon ? "active" : "" %>">
              <%= escHtml(l.getTenloai()) %>
            </a>
          <%
              }
            }
          %>
        </div>
      </div>
    </div>

    <!-- DANH SÁCH SÁCH -->
    <div class="col-lg-9">
      <div class="d-flex flex-wrap justify-content-between align-items-center mb-3">
        <h4 class="mb-0 fw-bold text-dark">
          <% if (mlSelected != null && !mlSelected.isEmpty()) { %>
            Sách theo loại: <span class="text-primary"><%= escHtml(mlSelected) %></span>
          <% } else if (!navTuKhoa.isEmpty()) { %>
            Kết quả tìm kiếm: "<span class="text-primary"><%= escHtml(navTuKhoa) %></span>"
          <% } else { %>
            Tất cả sách hiện có
          <% } %>
        </h4>
        <%
          ArrayList<sach> dssach = (ArrayList<sach>) request.getAttribute("dssach");
          int tongSach = dssach == null ? 0 : dssach.size();
        %>
        <span class="text-muted small">Tìm thấy <strong><%= tongSach %></strong> đầu sách</span>
      </div>

      <% if (dssach != null && !dssach.isEmpty()) { %>
        <div class="row row-cols-1 row-cols-sm-2 row-cols-md-3 g-4">
          <%
            for (sach s : dssach) {
              if (s == null) continue;
              String anhUrl = (s.getAnh() != null && !s.getAnh().trim().isEmpty())
                      ? s.getAnh().trim()
                      : "image_sach/no-image.svg";
              long slTon = s.getSoluong() == null ? 0L : s.getSoluong().longValue();
          %>
            <div class="col">
              <div class="card h-100 shadow-sm border-0">
                <img src="<%= escHtml(anhUrl) %>"
                     onerror="this.onerror=null;this.src='image_sach/no-image.svg';"
                     class="card-img-top book-img"
                     alt="<%= escHtml(s.getTensach()) %>">
                <div class="card-body d-flex flex-column">
                  <h6 class="card-title fw-bold book-title" title="<%= escHtml(s.getTensach()) %>">
                    <%= escHtml(s.getTensach()) %>
                  </h6>
                  <p class="card-text text-muted small mb-2">
                    Tác giả: <%= escHtml(s.getTacgia() != null && !s.getTacgia().isEmpty() ? s.getTacgia() : "Đang cập nhật") %>
                  </p>
                  <div class="mt-auto">
                    <div class="d-flex justify-content-between align-items-center mb-3">
                      <span class="fs-6 fw-bold text-danger"><%= formatTien(s.getGia()) %></span>
                      <span class="badge <%= slTon > 0 ? "bg-success-subtle text-success" : "bg-secondary-subtle text-secondary" %>">
                        <%= slTon > 0 ? "Còn " + slTon : "Hết hàng" %>
                      </span>
                    </div>
                    <form action="giohangController" method="post" class="d-grid">
                      <input type="hidden" name="ms" value="<%= escHtml(s.getMasach()) %>">
                      <input type="hidden" name="ts" value="<%= escHtml(s.getTensach()) %>">
                      <input type="hidden" name="gia" value="<%= s.getGia() == null ? 0L : s.getGia() %>">
                      <button type="submit" class="btn btn-primary btn-sm fw-semibold" <%= slTon <= 0 ? "disabled" : "" %>>
                        Đặt mua
                      </button>
                    </form>
                  </div>
                </div>
              </div>
            </div>
          <% } %>
        </div>
      <% } else { %>
        <div class="alert alert-info">
          Không tìm thấy sách phù hợp. <a href="tcController" class="alert-link">Xem tất cả sách</a>
        </div>
      <% } %>
    </div>
  </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
