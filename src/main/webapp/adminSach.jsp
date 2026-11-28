<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.net.URLEncoder" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="loai.loai" %>
<%@ page import="sach.sach" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>BookStore - Quản lý sách</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css" rel="stylesheet">
</head>
<body>

<%@ include file="adminSidebar.jsp" %>

<main class="admin-main">
  <div class="d-flex flex-wrap justify-content-between align-items-center mb-4">
    <div>
      <h2 class="fw-bold mb-1" style="font-size: 1.65rem;">Quản lý sách</h2>
      <p class="text-muted mb-0">Thêm mới, chỉnh sửa thông tin, giá bán và ảnh bìa sách</p>
    </div>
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
    sach editSach = (sach) request.getAttribute("editSach");
    boolean dangSua = editSach != null;
    ArrayList<loai> dsloai = (ArrayList<loai>) request.getAttribute("dsloai");
    String tuKhoa = (String) request.getAttribute("txttk");
    if (tuKhoa == null) tuKhoa = "";
  %>

  <div class="dash-card p-4 mb-4">
    <h5 class="fw-bold mb-3">
      <i class="fa-solid <%= dangSua ? "fa-pen-to-square text-warning" : "fa-circle-plus text-primary" %> me-2"></i>
      <%= dangSua ? "Cập nhật sách: " + escHtml(editSach.getMasach()) : "Thêm sách mới" %>
    </h5>
    <form action="adminSachController" method="post" enctype="multipart/form-data">
      <input type="hidden" name="action" value="<%= dangSua ? "sua" : "them" %>">
      <div class="row g-3">
        <div class="col-md-3">
          <label class="form-label small fw-semibold">Mã sách <span class="text-danger">*</span></label>
          <input type="text" class="form-control" name="masach" maxlength="50" required
                 value="<%= dangSua ? escHtml(editSach.getMasach()) : "" %>"
                 <%= dangSua ? "readonly" : "" %>>
        </div>
        <div class="col-md-5">
          <label class="form-label small fw-semibold">Tên sách <span class="text-danger">*</span></label>
          <input type="text" class="form-control" name="tensach" maxlength="50" required
                 value="<%= dangSua ? escHtml(editSach.getTensach()) : "" %>">
        </div>
        <div class="col-md-4">
          <label class="form-label small fw-semibold">Danh mục loại <span class="text-danger">*</span></label>
          <select class="form-select" name="maloai" required>
            <option value="">-- Chọn loại sách --</option>
            <%
              if (dsloai != null) {
                for (loai l : dsloai) {
                  if (l == null) continue;
                  boolean sel = dangSua && l.getMaloai() != null && l.getMaloai().equals(editSach.getMaloai());
            %>
              <option value="<%= escHtml(l.getMaloai()) %>" <%= sel ? "selected" : "" %>>
                <%= escHtml(l.getTenloai()) %> (<%= escHtml(l.getMaloai()) %>)
              </option>
            <%
                }
              }
            %>
          </select>
        </div>
        <div class="col-md-4">
          <label class="form-label small fw-semibold">Tác giả</label>
          <input type="text" class="form-control" name="tacgia" maxlength="50"
                 value="<%= dangSua ? escHtml(editSach.getTacgia()) : "" %>">
        </div>
        <div class="col-md-3">
          <label class="form-label small fw-semibold">Giá bán (VNĐ) <span class="text-danger">*</span></label>
          <input type="number" class="form-control" name="gia" min="0" required
                 value="<%= dangSua && editSach.getGia() != null ? editSach.getGia() : 0 %>">
        </div>
        <div class="col-md-3">
          <label class="form-label small fw-semibold">Số lượng tồn <span class="text-danger">*</span></label>
          <input type="number" class="form-control" name="soluong" min="0" required
                 value="<%= dangSua && editSach.getSoluong() != null ? editSach.getSoluong() : 0 %>">
        </div>
        <div class="col-md-2">
          <label class="form-label small fw-semibold">Số tập</label>
          <input type="text" class="form-control" name="sotap" maxlength="50"
                 value="<%= dangSua && editSach.getSotap() != null ? escHtml(editSach.getSotap()) : "1" %>">
        </div>
        <div class="col-md-6">
          <label class="form-label small fw-semibold">Upload ảnh bìa mới</label>
          <input type="file" class="form-control" name="anhFile" accept="image/*">
        </div>
        <div class="col-md-6">
          <label class="form-label small fw-semibold">Hoặc đường dẫn ảnh (vd: image_sach/b1.jpg)</label>
          <input type="text" class="form-control" name="anhText" maxlength="50"
                 value="<%= dangSua && editSach.getAnh() != null ? escHtml(editSach.getAnh()) : "" %>"
                 placeholder="Để trống khi sửa để giữ nguyên ảnh cũ">
        </div>
      </div>
      <div class="mt-3 d-flex gap-2">
        <button type="submit" class="btn btn-primary fw-semibold px-4">
          <%= dangSua ? "Lưu cập nhật" : "Thêm sách" %>
        </button>
        <% if (dangSua) { %>
          <a href="adminSachController" class="btn btn-outline-secondary">Hủy sửa</a>
        <% } %>
      </div>
    </form>
  </div>

  <div class="dash-card overflow-hidden">
    <div class="p-4 pb-3 d-flex flex-wrap justify-content-between align-items-center gap-2">
      <h5 class="fw-bold mb-0">Danh sách sách</h5>
      <form action="adminSachController" method="get" class="d-flex gap-2">
        <input type="search" class="form-control form-control-sm" name="txttk"
               value="<%= escHtml(tuKhoa) %>" placeholder="Tìm tên sách, tác giả...">
        <button type="submit" class="btn btn-outline-primary btn-sm px-3">Tìm</button>
      </form>
    </div>
    <div class="table-responsive">
      <table class="table dash-table table-hover">
        <thead>
          <tr>
            <th>Ảnh</th>
            <th>Mã</th>
            <th>Tên sách</th>
            <th>Tác giả</th>
            <th>Loại</th>
            <th class="text-end">Giá bán</th>
            <th class="text-center">Tồn kho</th>
            <th class="text-center">Thao tác</th>
          </tr>
        </thead>
        <tbody>
          <%
            ArrayList<sach> dssach = (ArrayList<sach>) request.getAttribute("dssach");
            if (dssach != null && !dssach.isEmpty()) {
              for (sach s : dssach) {
                if (s == null) continue;
                String anhUrl = (s.getAnh() != null && !s.getAnh().trim().isEmpty())
                        ? s.getAnh().trim()
                        : "image_sach/no-image.svg";
                String maUrl = URLEncoder.encode(s.getMasach(), "UTF-8");
          %>
            <tr>
              <td>
                <img src="<%= escHtml(anhUrl) %>"
                     onerror="this.onerror=null;this.src='image_sach/no-image.svg';"
                     alt="" style="width: 42px; height: 56px; object-fit: contain; border-radius: 4px;">
              </td>
              <td class="fw-bold text-primary"><%= escHtml(s.getMasach()) %></td>
              <td class="fw-semibold"><%= escHtml(s.getTensach()) %></td>
              <td class="text-muted"><%= escHtml(s.getTacgia()) %></td>
              <td><span class="badge bg-light text-dark border"><%= escHtml(s.getMaloai()) %></span></td>
              <td class="text-end fw-bold text-dark"><%= formatTien(s.getGia()) %></td>
              <td class="text-center"><%= s.getSoluong() == null ? 0 : s.getSoluong() %></td>
              <td class="text-center">
                <div class="d-inline-flex gap-1">
                  <a href="adminSachController?edit=<%= maUrl %>" class="btn btn-outline-primary btn-sm">Sửa</a>
                  <form action="adminSachController" method="post"
                        onsubmit="return confirm('Xóa sách này?');">
                    <input type="hidden" name="action" value="xoa">
                    <input type="hidden" name="masach" value="<%= escHtml(s.getMasach()) %>">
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
              <td colspan="8" class="text-center text-muted py-4">Không có sách nào.</td>
            </tr>
          <% } %>
        </tbody>
      </table>
    </div>
  </div>
</main>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
