<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="thongke.doanhthungay" %>
<%@ page import="thongke.doanhthuthang" %>
<%@ page import="thongke.sachbanchay" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>BookStore - Thống kê doanh thu</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css" rel="stylesheet">
</head>
<body>

<%@ include file="adminSidebar.jsp" %>

<%
  Integer namChon = (Integer) request.getAttribute("namChon");
  ArrayList<Integer> dsNam = (ArrayList<Integer>) request.getAttribute("dsNam");
  ArrayList<doanhthuthang> dsThang = (ArrayList<doanhthuthang>) request.getAttribute("dsThang");
  ArrayList<doanhthungay> dsNgay = (ArrayList<doanhthungay>) request.getAttribute("dsNgay");
  ArrayList<sachbanchay> dsTopSach = (ArrayList<sachbanchay>) request.getAttribute("dsTopSach");
  Long tongDoanhThuNam = (Long) request.getAttribute("tongDoanhThuNam");
  Integer tongDonNam = (Integer) request.getAttribute("tongDonNam");
  Long tongSachBan = (Long) request.getAttribute("tongSachBan");
  String loi = (String) request.getAttribute("loi");
%>

<main class="admin-main">
  <div class="d-flex flex-wrap justify-content-between align-items-center gap-2 mb-4">
    <div>
      <h2 class="fw-bold mb-1" style="font-size: 1.65rem;">Thống kê doanh thu</h2>
      <p class="text-muted mb-0">Báo cáo doanh thu theo tháng, ngày và sách bán chạy</p>
    </div>
    <form action="adminDoanhThuController" method="get" class="d-flex align-items-center gap-2">
      <label class="small fw-semibold text-muted mb-0">Lọc theo năm:</label>
      <select name="nam" class="form-select form-select-sm" style="width: 150px;" onchange="this.form.submit()">
        <option value="all" <%= namChon == null ? "selected" : "" %>>Tất cả các năm</option>
        <%
          if (dsNam != null) {
            for (Integer n : dsNam) {
              if (n == null) continue;
        %>
          <option value="<%= n %>" <%= (namChon != null && namChon.equals(n)) ? "selected" : "" %>>Năm <%= n %></option>
        <%
            }
          }
        %>
      </select>
    </form>
  </div>

  <% if (loi != null) { %>
    <div class="alert alert-danger"><%= escHtml(loi) %></div>
  <% } %>

  <div class="row g-4 mb-4">
    <div class="col-md-4">
      <div class="dash-card p-4">
        <div class="text-muted small fw-semibold mb-1">Doanh thu đã thanh toán</div>
        <div class="fs-3 fw-bold text-primary"><%= formatTien(tongDoanhThuNam) %></div>
      </div>
    </div>
    <div class="col-md-4">
      <div class="dash-card p-4">
        <div class="text-muted small fw-semibold mb-1">Số đơn đã thanh toán</div>
        <div class="fs-3 fw-bold text-success"><%= tongDonNam == null ? 0 : tongDonNam %> đơn</div>
      </div>
    </div>
    <div class="col-md-4">
      <div class="dash-card p-4">
        <div class="text-muted small fw-semibold mb-1">Tổng số cuốn sách đã đặt</div>
        <div class="fs-3 fw-bold text-dark"><%= formatSo(tongSachBan) %> cuốn</div>
      </div>
    </div>
  </div>

  <div class="row g-4 mb-4">
    <div class="col-lg-7">
      <div class="dash-card p-4 h-100">
        <h5 class="fw-bold mb-3">Biểu đồ doanh thu 12 tháng</h5>
        <div style="height: 290px;">
          <canvas id="detailRevenueChart"></canvas>
        </div>
      </div>
    </div>
    <div class="col-lg-5">
      <div class="dash-card overflow-hidden h-100">
        <div class="p-4 pb-3">
          <h5 class="fw-bold mb-0">Doanh thu theo ngày</h5>
        </div>
        <div class="table-responsive" style="max-height: 290px; overflow-y: auto;">
          <table class="table dash-table">
            <thead>
              <tr>
                <th>Ngày</th>
                <th class="text-center">Số đơn</th>
                <th class="text-end">Doanh thu</th>
              </tr>
            </thead>
            <tbody>
              <%
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                if (dsNgay != null && !dsNgay.isEmpty()) {
                  for (doanhthungay dn : dsNgay) {
              %>
                <tr>
                  <td class="fw-semibold"><%= dn.getNgay() != null ? sdf.format(dn.getNgay()) : "N/A" %></td>
                  <td class="text-center"><%= dn.getSoDon() %></td>
                  <td class="text-end fw-bold text-primary"><%= formatTien(dn.getDoanhThu()) %></td>
                </tr>
              <%
                  }
                } else {
              %>
                <tr>
                  <td colspan="3" class="text-center text-muted py-4">Chưa có doanh thu phát sinh.</td>
                </tr>
              <% } %>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  </div>

  <div class="dash-card overflow-hidden">
    <div class="p-4 pb-3">
      <h5 class="fw-bold mb-0">Top 10 sách bán chạy</h5>
    </div>
    <div class="table-responsive">
      <table class="table dash-table table-hover">
        <thead>
          <tr>
            <th>#</th>
            <th>Mã sách</th>
            <th>Tên sách</th>
            <th>Tác giả</th>
            <th>Danh mục</th>
            <th class="text-center">Đã bán</th>
            <th class="text-end">Doanh thu ước tính</th>
          </tr>
        </thead>
        <tbody>
          <%
            if (dsTopSach != null && !dsTopSach.isEmpty()) {
              int rank = 1;
              for (sachbanchay sb : dsTopSach) {
          %>
            <tr>
              <td class="fw-bold text-muted"><%= rank++ %></td>
              <td class="fw-bold text-primary"><%= escHtml(sb.getMasach()) %></td>
              <td class="fw-semibold"><%= escHtml(sb.getTensach()) %></td>
              <td class="text-muted"><%= escHtml(sb.getTacgia()) %></td>
              <td><span class="badge bg-light text-dark border"><%= escHtml(sb.getTenloai()) %></span></td>
              <td class="text-center fw-bold"><%= sb.getSoLuongBan() %></td>
              <td class="text-end fw-bold text-success"><%= formatTien(sb.getDoanhThu()) %></td>
            </tr>
          <%
              }
            } else {
          %>
            <tr>
              <td colspan="7" class="text-center text-muted py-4">Chưa có dữ liệu sách bán.</td>
            </tr>
          <% } %>
        </tbody>
      </table>
    </div>
  </div>
</main>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/chart.js@4.4.3/dist/chart.umd.min.js"></script>
<script>
  (function () {
    const labels = [
      <%
        if (dsThang != null && !dsThang.isEmpty()) {
          for (int i = 0; i < dsThang.size(); i++) {
            out.print("\"T" + dsThang.get(i).getThang() + "\"");
            if (i < dsThang.size() - 1) out.print(", ");
          }
        } else {
          out.print("\"T1\",\"T2\",\"T3\",\"T4\",\"T5\",\"T6\",\"T7\",\"T8\",\"T9\",\"T10\",\"T11\",\"T12\"");
        }
      %>
    ];
    const dataValues = [
      <%
        if (dsThang != null && !dsThang.isEmpty()) {
          for (int i = 0; i < dsThang.size(); i++) {
            out.print(dsThang.get(i).getDoanhThu());
            if (i < dsThang.size() - 1) out.print(", ");
          }
        } else {
          out.print("0,0,0,0,0,0,0,0,0,0,0,0");
        }
      %>
    ];

    const ctx = document.getElementById('detailRevenueChart');
    if (ctx) {
      new Chart(ctx, {
        type: 'bar',
        data: {
          labels: labels,
          datasets: [{
            label: 'Doanh thu',
            data: dataValues,
            backgroundColor: '#0284c7',
            borderRadius: { topLeft: 6, topRight: 6 },
            borderSkipped: 'bottom',
            barPercentage: 0.58
          }]
        },
        options: {
          responsive: true,
          maintainAspectRatio: false,
          plugins: {
            legend: { display: false },
            tooltip: {
              callbacks: {
                label: function (context) {
                  return ' ' + Number(context.raw || 0).toLocaleString('vi-VN') + 'đ';
                }
              }
            }
          },
          scales: {
            x: { grid: { display: false } },
            y: {
              beginAtZero: true,
              grid: { color: '#f1f5f9' },
              border: { display: false },
              ticks: {
                callback: function (value) {
                  return Number(value).toLocaleString('vi-VN') + 'đ';
                }
              }
            }
          }
        }
      });
    }
  })();
</script>
</body>
</html>
