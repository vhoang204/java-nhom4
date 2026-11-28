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
        return nf.format(v) + "đ";
    }

    private static String formatSo(Long val) {
        long v = val == null ? 0L : val.longValue();
        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));
        return nf.format(v);
    }
%>
<%
    quantri navAdmin = (quantri) session.getAttribute("admin");
    String activeMenu = (String) request.getAttribute("activeMenu");
    if (activeMenu == null) {
        activeMenu = "";
    }
%>
<style>
  body {
    background-color: #f3f4f6;
    font-family: 'Segoe UI', system-ui, -apple-system, Roboto, sans-serif;
    color: #111827;
    margin: 0;
  }

  .admin-sidebar {
    position: fixed;
    top: 0;
    left: 0;
    width: 240px;
    height: 100vh;
    background-color: #111827;
    color: #e5e7eb;
    display: flex;
    flex-direction: column;
    z-index: 1040;
    padding: 20px 14px;
    overflow-y: auto;
    transition: transform 0.25s ease;
  }

  .sidebar-brand {
    display: flex;
    align-items: center;
    gap: 10px;
    padding: 8px 10px 20px 10px;
    border-bottom: 1px solid #1f2937;
    margin-bottom: 18px;
    text-decoration: none;
  }

  .sidebar-brand i {
    font-size: 1.5rem;
    color: #38bdf8;
  }

  .sidebar-brand span {
    font-size: 1.15rem;
    font-weight: 800;
    letter-spacing: 0.06em;
    color: #38bdf8;
    text-transform: uppercase;
  }

  .sidebar-nav {
    list-style: none;
    padding: 0;
    margin: 0;
    display: flex;
    flex-direction: column;
    gap: 6px;
  }

  .sidebar-link {
    display: flex;
    align-items: center;
    gap: 12px;
    padding: 11px 14px;
    border-radius: 8px;
    color: #9ca3af;
    text-decoration: none;
    font-size: 0.94rem;
    font-weight: 500;
    transition: all 0.18s ease;
  }

  .sidebar-link i {
    width: 18px;
    text-align: center;
    font-size: 1rem;
  }

  .sidebar-link:hover {
    background-color: #1f2937;
    color: #f9fafb;
  }

  .sidebar-link.active {
    background-color: #1f2937;
    color: #ffffff;
    font-weight: 600;
  }

  .sidebar-link.active i {
    color: #38bdf8;
  }

  .sidebar-footer {
    margin-top: auto;
    padding-top: 16px;
    border-top: 1px solid #1f2937;
  }

  .sidebar-user {
    display: flex;
    align-items: center;
    gap: 10px;
    padding: 8px 10px 12px 10px;
    font-size: 0.88rem;
    color: #d1d5db;
  }

  .sidebar-user-avatar {
    width: 34px;
    height: 34px;
    border-radius: 50%;
    background-color: #1f2937;
    color: #38bdf8;
    display: flex;
    align-items: center;
    justify-content: center;
    font-weight: 700;
  }

  .admin-main {
    margin-left: 240px;
    min-height: 100vh;
    background-color: #f3f4f6;
    padding: 24px 32px;
  }

  .dash-card {
    background-color: #ffffff;
    border-radius: 12px;
    border: none;
    box-shadow: 0 1px 3px rgba(15, 23, 42, 0.06), 0 1px 2px rgba(15, 23, 42, 0.04);
  }

  .dash-table {
    margin-bottom: 0;
  }

  .dash-table thead th {
    background-color: #f9fafb;
    color: #6b7280;
    font-size: 0.78rem;
    font-weight: 700;
    text-transform: uppercase;
    letter-spacing: 0.04em;
    border-top: none;
    border-bottom: 1px solid #e5e7eb;
    padding: 13px 16px;
    white-space: nowrap;
  }

  .dash-table tbody td {
    border-left: none;
    border-right: none;
    border-bottom: 1px solid #f1f5f9;
    padding: 14px 16px;
    vertical-align: middle;
    font-size: 0.93rem;
  }

  .dash-table tbody tr:last-child td {
    border-bottom: none;
  }

  .pill-done {
    display: inline-block;
    padding: 5px 12px;
    border-radius: 9999px;
    background-color: #dcfce7;
    color: #15803d;
    font-size: 0.8rem;
    font-weight: 600;
  }

  .pill-pending {
    display: inline-block;
    padding: 5px 12px;
    border-radius: 9999px;
    background-color: #fef3c7;
    color: #b45309;
    font-size: 0.8rem;
    font-weight: 600;
  }

  .mobile-topbar {
    display: none;
    background-color: #111827;
    color: #ffffff;
    padding: 12px 16px;
    align-items: center;
    justify-content: space-between;
  }

  @media (max-width: 991.98px) {
    .mobile-topbar {
      display: flex;
    }
    .admin-sidebar {
      transform: translateX(-100%);
    }
    .admin-sidebar.show {
      transform: translateX(0);
    }
    .admin-main {
      margin-left: 0;
      padding: 20px 16px;
    }
  }
</style>

<div class="mobile-topbar">
  <a href="adminDashboardController" class="text-decoration-none d-flex align-items-center gap-2">
    <i class="fa-solid fa-book-open" style="color: #38bdf8;"></i>
    <strong style="color: #38bdf8; letter-spacing: 0.05em;">BOOKSTORE</strong>
  </a>
  <button class="btn btn-sm btn-outline-light" type="button"
          onclick="document.getElementById('adminSidebar').classList.toggle('show');">
    <i class="fa-solid fa-bars"></i>
  </button>
</div>

<aside id="adminSidebar" class="admin-sidebar">
  <a href="adminDashboardController" class="sidebar-brand">
    <i class="fa-solid fa-book-open"></i>
    <span>BOOKSTORE</span>
  </a>

  <ul class="sidebar-nav">
    <li>
      <a href="adminDashboardController"
         class="sidebar-link <%= "dashboard".equals(activeMenu) ? "active" : "" %>">
        <i class="fa-solid fa-gauge-high"></i>
        <span>Tổng quan</span>
      </a>
    </li>
    <li>
      <a href="adminSachController"
         class="sidebar-link <%= "sach".equals(activeMenu) ? "active" : "" %>">
        <i class="fa-solid fa-book"></i>
        <span>Quản lý sách</span>
      </a>
    </li>
    <li>
      <a href="adminDonHangController"
         class="sidebar-link <%= "donhang".equals(activeMenu) ? "active" : "" %>">
        <i class="fa-solid fa-receipt"></i>
        <span>Đơn hàng</span>
      </a>
    </li>
    <li>
      <a href="adminKhachHangController"
         class="sidebar-link <%= "khachhang".equals(activeMenu) ? "active" : "" %>">
        <i class="fa-solid fa-users"></i>
        <span>Khách hàng</span>
      </a>
    </li>
    <li>
      <a href="adminLoaiController"
         class="sidebar-link <%= "loai".equals(activeMenu) ? "active" : "" %>">
        <i class="fa-solid fa-layer-group"></i>
        <span>Danh mục sách</span>
      </a>
    </li>
    <li>
      <a href="adminDoanhThuController"
         class="sidebar-link <%= "doanhthu".equals(activeMenu) ? "active" : "" %>">
        <i class="fa-solid fa-chart-line"></i>
        <span>Doanh thu</span>
      </a>
    </li>
  </ul>

  <div class="sidebar-footer">
    <% if (navAdmin != null) { %>
      <div class="sidebar-user">
        <div class="sidebar-user-avatar">
          <%= escHtml(navAdmin.getTendangnhap() != null && !navAdmin.getTendangnhap().isEmpty()
                  ? navAdmin.getTendangnhap().substring(0, 1).toUpperCase() : "A") %>
        </div>
        <div>
          <div class="fw-semibold text-white"><%= escHtml(navAdmin.getTendangnhap()) %></div>
          <div style="font-size: 0.75rem; color: #9ca3af;">Quản trị viên</div>
        </div>
      </div>
    <% } %>
    <div class="d-grid gap-2">
      <a href="tcController" class="btn btn-sm btn-outline-info text-start">
        <i class="fa-solid fa-store me-2"></i>Về trang bán hàng
      </a>
      <a href="adminDangNhapController?action=dangxuat" class="btn btn-sm btn-outline-danger text-start">
        <i class="fa-solid fa-right-from-bracket me-2"></i>Đăng xuất
      </a>
    </div>
  </div>
</aside>
