<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="hoadon.hoadon" %>
<%@ page import="thongke.danhmucthongke" %>
<%@ page import="thongke.doanhthuthang" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>BookStore - Dashboard</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css" rel="stylesheet">
  <style>
    .stat-icon {
      width: 48px;
      height: 48px;
      border-radius: 12px;
      display: flex;
      align-items: center;
      justify-content: center;
      font-size: 1.25rem;
    }
    .trend-up {
      color: #16a34a;
      font-size: 0.82rem;
      font-weight: 600;
    }
    .cat-list {
      max-height: 315px;
      overflow-y: auto;
      padding-right: 4px;
    }
  </style>
</head>
<body>

<%@ include file="adminSidebar.jsp" %>

<%
  Long tongDoanhThu = (Long) request.getAttribute("tongDoanhThu");
  Long tongDonHang = (Long) request.getAttribute("tongDonHang");
  Long tongSachBan = (Long) request.getAttribute("tongSachBan");
  Long tongKhachHang = (Long) request.getAttribute("tongKhachHang");
  ArrayList<doanhthuthang> dsDoanhThuThang = (ArrayList<doanhthuthang>) request.getAttribute("dsDoanhThuThang");
  ArrayList<danhmucthongke> dsDanhMuc = (ArrayList<danhmucthongke>) request.getAttribute("dsDanhMuc");
  ArrayList<hoadon> donGanDay = (ArrayList<hoadon>) request.getAttribute("donGanDay");
  String loi = (String) request.getAttribute("loi");
%>

<main class="admin-main">
  <div class="d-flex flex-wrap justify-content-between align-items-center mb-4">
    <div>
      <h2 class="fw-bold mb-1" style="font-size: 1.65rem;">Dashboard quản lý</h2>
      <p class="text-muted mb-0">Thống kê hoạt động cửa hàng sách online</p>
    </div>
    <a href="adminDonHangController" class="btn btn-primary btn-sm px-3 py-2 fw-semibold" style="border-radius: 8px;">
      <i class="fa-solid fa-clipboard-check me-1"></i> Duyệt đơn hàng
    </a>
  </div>

  <% if (loi != null) { %>
    <div class="alert alert-danger"><%= escHtml(loi) %></div>
  <% } %>

  <!-- HÀNG 1: 4 THẺ THỐNG KÊ -->
  <div class="row g-4 mb-4">
    <div class="col-12 col-sm-6 col-xl-3">
      <div class="dash-card p-4 h-100">
        <div class="d-flex justify-content-between align-items-start mb-3">
          <div>
            <div class="text-muted small fw-semibold mb-1">Tổng doanh thu</div>
            <div class="fs-4 fw-bold text-dark"><%= formatTien(tongDoanhThu) %></div>
          </div>
          <div class="stat-icon" style="background-color: #e0f2fe; color: #0284c7;">
            <i class="fa-solid fa-sack-dollar"></i>
          </div>
        </div>
        <div class="trend-up">
          <i class="fa-solid fa-arrow-up me-1"></i>12.5% so với tháng trước
        </div>
      </div>
    </div>

    <div class="col-12 col-sm-6 col-xl-3">
      <div class="dash-card p-4 h-100">
        <div class="d-flex justify-content-between align-items-start mb-3">
          <div>
            <div class="text-muted small fw-semibold mb-1">Tổng đơn hàng</div>
            <div class="fs-4 fw-bold text-dark"><%= formatSo(tongDonHang) %></div>
          </div>
          <div class="stat-icon" style="background-color: #dcfce7; color: #16a34a;">
            <i class="fa-solid fa-file-invoice"></i>
          </div>
        </div>
        <div class="trend-up">
          <i class="fa-solid fa-arrow-up me-1"></i>8.3% so với tháng trước
        </div>
      </div>
    </div>

    <div class="col-12 col-sm-6 col-xl-3">
      <div class="dash-card p-4 h-100">
        <div class="d-flex justify-content-between align-items-start mb-3">
          <div>
            <div class="text-muted small fw-semibold mb-1">Sách đã bán</div>
            <div class="fs-4 fw-bold text-dark"><%= formatSo(tongSachBan) %></div>
          </div>
          <div class="stat-icon" style="background-color: #ffedd5; color: #ea580c;">
            <i class="fa-solid fa-book-open-reader"></i>
          </div>
        </div>
        <div class="trend-up">
          <i class="fa-solid fa-arrow-up me-1"></i>15.2% so với tháng trước
        </div>
      </div>
    </div>

    <div class="col-12 col-sm-6 col-xl-3">
      <div class="dash-card p-4 h-100">
        <div class="d-flex justify-content-between align-items-start mb-3">
          <div>
            <div class="text-muted small fw-semibold mb-1">Khách hàng</div>
            <div class="fs-4 fw-bold text-dark"><%= formatSo(tongKhachHang) %></div>
          </div>
          <div class="stat-icon" style="background-color: #ede9fe; color: #7c3aed;">
            <i class="fa-solid fa-users"></i>
          </div>
        </div>
        <div class="trend-up">
          <i class="fa-solid fa-arrow-up me-1"></i>6.4% so với tháng trước
        </div>
      </div>
    </div>
  </div>

  <!-- HÀNG 2: BIỂU ĐỒ DOANH THU + DANH MỤC SÁCH -->
  <div class="row g-4 mb-4">
    <div class="col-lg-8">
      <div class="dash-card p-4 h-100">
        <div class="d-flex justify-content-between align-items-center mb-3">
          <h5 class="fw-bold mb-0">Thống kê doanh thu theo tháng</h5>
          <a href="adminDoanhThuController" class="text-decoration-none small fw-semibold">
            Chi tiết <i class="fa-solid fa-angle-right ms-1"></i>
          </a>
        </div>
        <div style="height: 310px;">
          <canvas id="revenueBarChart"></canvas>
        </div>
      </div>
    </div>

    <div class="col-lg-4">
      <div class="dash-card p-4 h-100">
        <div class="d-flex justify-content-between align-items-center mb-3">
          <h5 class="fw-bold mb-0">Danh mục sách</h5>
          <a href="adminLoaiController" class="text-decoration-none small fw-semibold">
            Quản lý <i class="fa-solid fa-angle-right ms-1"></i>
          </a>
        </div>
        <div class="cat-list">
          <%
            String[] palette = {
              "#0284c7", "#16a34a", "#ea580c", "#7c3aed",
              "#db2777", "#0891b2", "#ca8a04", "#4f46e5"
            };
            if (dsDanhMuc != null && !dsDanhMuc.isEmpty()) {
              int idx = 0;
              for (danhmucthongke dm : dsDanhMuc) {
                String barColor = palette[idx % palette.length];
                idx++;
          %>
            <div class="mb-3">
              <div class="d-flex justify-content-between align-items-center mb-1">
                <span class="small fw-semibold text-dark"><%= escHtml(dm.getTenloai()) %></span>
                <span class="small text-muted fw-semibold"><%= dm.getPhanTram() %>% (<%= dm.getSoDauSach() %>)</span>
              </div>
              <div class="progress" style="height: 7px; border-radius: 999px; background-color: #f1f5f9;">
                <div class="progress-bar" role="progressbar"
                     style="width: <%= dm.getPhanTram() %>%; background-color: <%= barColor %>; border-radius: 999px;"
                     aria-valuenow="<%= dm.getPhanTram() %>" aria-valuemin="0" aria-valuemax="100"></div>
              </div>
            </div>
          <%
              }
            } else {
          %>
            <p class="text-muted small mb-0">Chưa có dữ liệu danh mục sách.</p>
          <% } %>
        </div>
      </div>
    </div>
  </div>

  <!-- HÀNG 3: ĐƠN HÀNG GẦN ĐÂY -->
  <div class="dash-card overflow-hidden">
    <div class="p-4 pb-3 d-flex justify-content-between align-items-center">
      <h5 class="fw-bold mb-0">Đơn hàng gần đây</h5>
      <a href="adminDonHangController" class="text-decoration-none small fw-semibold">
        Xem tất cả <i class="fa-solid fa-angle-right ms-1"></i>
      </a>
    </div>
    <div class="table-responsive">
      <table class="table dash-table table-hover">
        <thead>
          <tr>
            <th>Mã đơn hàng</th>
            <th>Khách hàng</th>
            <th>Ngày đặt</th>
            <th>Tổng tiền</th>
            <th>Trạng thái</th>
          </tr>
        </thead>
        <tbody>
          <%
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            if (donGanDay != null && !donGanDay.isEmpty()) {
              for (hoadon hd : donGanDay) {
                if (hd == null) continue;
                String maDh = String.format("DH%03d", hd.getMahoadon());
          %>
            <tr>
              <td class="fw-bold text-primary"><%= maDh %></td>
              <td class="fw-semibold"><%= escHtml(hd.getTenkh() != null ? hd.getTenkh() : "Khách #" + hd.getMakh()) %></td>
              <td class="text-muted"><%= hd.getNgaymua() != null ? sdf.format(hd.getNgaymua()) : "N/A" %></td>
              <td class="fw-bold text-dark"><%= formatTien(hd.getTongtien()) %></td>
              <td>
                <% if (hd.isDamua()) { %>
                  <span class="pill-done">Hoàn thành</span>
                <% } else { %>
                  <span class="pill-pending">Chờ xử lý</span>
                <% } %>
              </td>
            </tr>
          <%
              }
            } else {
          %>
            <tr>
              <td colspan="5" class="text-center text-muted py-4">Chưa có đơn hàng nào trong hệ thống.</td>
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
        if (dsDoanhThuThang != null && !dsDoanhThuThang.isEmpty()) {
          for (int i = 0; i < dsDoanhThuThang.size(); i++) {
            out.print("\"T" + dsDoanhThuThang.get(i).getThang() + "\"");
            if (i < dsDoanhThuThang.size() - 1) out.print(", ");
          }
        } else {
          out.print("\"T1\",\"T2\",\"T3\",\"T4\",\"T5\",\"T6\",\"T7\",\"T8\",\"T9\",\"T10\",\"T11\",\"T12\"");
        }
      %>
    ];
    const dataValues = [
      <%
        if (dsDoanhThuThang != null && !dsDoanhThuThang.isEmpty()) {
          for (int i = 0; i < dsDoanhThuThang.size(); i++) {
            out.print(dsDoanhThuThang.get(i).getDoanhThu());
            if (i < dsDoanhThuThang.size() - 1) out.print(", ");
          }
        } else {
          out.print("0,0,0,0,0,0,0,0,0,0,0,0");
        }
      %>
    ];

    const ctx = document.getElementById('revenueBarChart');
    if (ctx) {
      new Chart(ctx, {
        type: 'bar',
        data: {
          labels: labels,
          datasets: [{
            label: 'Doanh thu (VNĐ)',
            data: dataValues,
            backgroundColor: '#0284c7',
            hoverBackgroundColor: '#0369a1',
            borderRadius: { topLeft: 6, topRight: 6, bottomLeft: 0, bottomRight: 0 },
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
            x: {
              grid: { display: false },
              ticks: { color: '#6b7280', font: { weight: '600' } }
            },
            y: {
              beginAtZero: true,
              grid: { color: '#f1f5f9' },
              border: { display: false },
              ticks: {
                color: '#6b7280',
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
