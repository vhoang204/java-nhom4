<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.net.URLEncoder" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="loai.loai" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>BookStore - Danh mục sách</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css" rel="stylesheet">
</head>
<body>

<%@ include file="adminSidebar.jsp" %>

<main class="admin-main">
  <div class="mb-4">
    <h2 class="fw-bold mb-1" style="font-size: 1.65rem;">Danh mục sách</h2>
    <p class="text-muted mb-0">Quản lý các thể loại sách trong hệ thống</p>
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
    loai editLoai = (loai) request.getAttribute("editLoai");
    boolean dangSua = editLoai != null;
  %>

  <div class="row g-4">
    <div class="col-lg-4">
      <div class="dash-card p-4">
        <h5 class="fw-bold mb-3">
          <i class="fa-solid <%= dangSua ? "fa-pen-to-square text-warning" : "fa-circle-plus text-primary" %> me-2"></i>
          <%= dangSua ? "Cập nhật loại sách" : "Thêm loại sách mới" %>
        </h5>
        <form action="adminLoaiController" method="post">
          <input type="hidden" name="action" value="<%= dangSua ? "sua" : "them" %>">
          <div class="mb-3">
            <label for="maloai" class="form-label small fw-semibold">Mã loại</label>
            <input type="text" class="form-control" id="maloai" name="maloai" maxlength="50" required
                   value="<%= dangSua ? escHtml(editLoai.getMaloai()) : "" %>"
                   <%= dangSua ? "readonly" : "" %>>
          </div>
          <div class="mb-3">
            <label for="tenloai" class="form-label small fw-semibold">Tên loại</label>
            <input type="text" class="form-control" id="tenloai" name="tenloai" maxlength="50" required
                   value="<%= dangSua ? escHtml(editLoai.getTenloai()) : "" %>">
          </div>
          <div class="d-flex gap-2">
            <button type="submit" class="btn btn-primary fw-semibold px-4">
              <%= dangSua ? "Lưu cập nhật" : "Thêm loại" %>
            </button>
            <% if (dangSua) { %>
              <a href="adminLoaiController" class="btn btn-outline-secondary">Hủy</a>
            <% } %>
          </div>
        </form>
      </div>
    </div>

    <div class="col-lg-8">
      <div class="dash-card overflow-hidden">
        <div class="p-4 pb-3">
          <h5 class="fw-bold mb-0">Danh sách danh mục</h5>
        </div>
        <div class="table-responsive">
          <table class="table dash-table table-hover">
            <thead>
              <tr>
                <th>Mã loại</th>
                <th>Tên loại sách</th>
                <th class="text-center" style="width: 170px;">Thao tác</th>
              </tr>
            </thead>
            <tbody>
              <%
                ArrayList<loai> dsloai = (ArrayList<loai>) request.getAttribute("dsloai");
                if (dsloai != null && !dsloai.isEmpty()) {
                  for (loai l : dsloai) {
                    if (l == null) continue;
                    String maUrl = URLEncoder.encode(l.getMaloai(), "UTF-8");
              %>
                <tr>
                  <td class="fw-bold text-primary"><%= escHtml(l.getMaloai()) %></td>
                  <td class="fw-semibold"><%= escHtml(l.getTenloai()) %></td>
                  <td class="text-center">
                    <div class="d-inline-flex gap-1">
                      <a href="adminLoaiController?edit=<%= maUrl %>" class="btn btn-outline-primary btn-sm">Sửa</a>
                      <form action="adminLoaiController" method="post"
                            onsubmit="return confirm('Xóa loại sách này?');">
                        <input type="hidden" name="action" value="xoa">
                        <input type="hidden" name="maloai" value="<%= escHtml(l.getMaloai()) %>">
                        <button type="submit" class="btn btn-outline-danger btn-sm">Xóa</button>
                      </form>
                    </div>
                  </td>
                </tr>
              <%
                  }
                } else {
              %>
                <tr>
                  <td colspan="3" class="text-center text-muted py-4">Chưa có loại sách nào.</td>
                </tr>
              <% } %>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  </div>
</main>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
