<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Admin Dashboard</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">

<style>
body {
	height: 100vh;
	overflow: hidden;
}

.sidebar {
	background-color: #343a40;
	color: white;
	height: 100vh;
	padding-top: 20px;
}

.sidebar a {
	color: #ddd;
	display: block;
	padding: 10px 15px;
	text-decoration: none;
}

.sidebar a:hover {
	background-color: #495057;
	color: white;
}

.content {
	overflow-y: auto;
	height: 100vh;
	padding: 20px;
}

.detail {
	background-color: #f8f9fa;
	border-left: 1px solid #ddd;
	height: 100vh;
	padding: 20px;
}

.stat-card {
	border-radius: 12px;
	box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
	padding: 20px;
	transition: all 0.2s ease;
}

.stat-card:hover {
	transform: translateY(-3px);
}

.stat-icon {
	font-size: 28px;
	opacity: 0.8;
}

h6 {
	font-weight: 600;
}
</style>
</head>
<body>

	<div class="container-fluid">
		<div class="row">

			<!-- 🧭 Cột trái: menu -->
			<%@include file="menuadmin.jsp"%>

			<!-- 📋 Cột giữa: nội dung chính -->
			<div class="col-10 content" id="main-content">
				<div class="container py-4">
					<h3 class="mb-4 fw-bold text-primary">📊 Thống kê hệ thống</h3>

					<!-- ==================== BOX 1: Tài khoản ==================== -->
					<div class="row g-3 mb-4">
						<div class="col-md-4">
							<div class="stat-card bg-white">
								<div class="d-flex justify-content-between align-items-center">
									<div>
										<h6>Tổng tài khoản</h6>
										<h4 class="text-primary">${tongTaiKhoan}</h4>
									</div>
									<i class="bi bi-people stat-icon text-primary"></i>
								</div>
							</div>
						</div>
						<div class="col-md-4">
							<div class="stat-card bg-white">
								<div class="d-flex justify-content-between align-items-center">
									<div>
										<h6>Tài khoản bị khóa</h6>
										<h4 class="text-danger">${soTaiKhoanKhoa}</h4>
									</div>
									<i class="bi bi-lock stat-icon text-danger"></i>
								</div>
							</div>
						</div>
						<div class="col-md-4">
							<div class="stat-card bg-white">
								<div class="d-flex justify-content-between align-items-center">
									<div>
										<h6>Tài khoản hoạt động</h6>
										<h4 class="text-success">${soTaiKhoanHoatDong}</h4>
									</div>
									<i class="bi bi-person-check stat-icon text-success"></i>
								</div>
							</div>
						</div>
					</div>

					<!-- ==================== BOX 2: Bài viết ==================== -->
					<div class="row g-3 mb-5">
						<div class="col-md-4">
							<div class="stat-card bg-white">
								<div class="d-flex justify-content-between align-items-center">
									<div>
										<h6>Tổng bài viết</h6>
										<h4 class="text-primary">${tongBaiViet}</h4>
									</div>
									<i class="bi bi-journal-text stat-icon text-primary"></i>
								</div>
							</div>
						</div>
						<div class="col-md-4">
							<div class="stat-card bg-white">
								<div class="d-flex justify-content-between align-items-center">
									<div>
										<h6>Bài chờ duyệt</h6>
										<h4 class="text-warning">${soChoDuyet}</h4>
									</div>
									<i class="bi bi-hourglass-split stat-icon text-warning"></i>
								</div>
							</div>
						</div>
						<div class="col-md-4">
							<div class="stat-card bg-white">
								<div class="d-flex justify-content-between align-items-center">
									<div>
										<h6>Bài đã duyệt</h6>
										<h4 class="text-success">${soDaDuyet}</h4>
									</div>
									<i class="bi bi-check-circle stat-icon text-success"></i>
								</div>
							</div>
						</div>
					</div>

					<!-- 🔽 Bộ chọn loại thống kê -->
					<div class="card shadow-sm mb-4">
						<div class="card-header fw-bold text-primary">⚙️ Chọn loại
							thống kê</div>
						<div class="card-body">
							<form action="ThongKeController" method="get"
								class="row g-3 align-items-end flex-wrap">

								<!-- Loại thống kê -->
								<div class="col-md-auto">
									<label class="form-label fw-semibold">Loại thống kê</label> <select
										class="form-select" id="loaiThongKe" name="loaiThongKe"
										onchange="hienTruongNhap()">
										<option value="">-- Chọn loại thống kê --</option>
										<option value="nam">Theo năm</option>
										<option value="thang">Theo tháng</option>
										<option value="ngay">Theo ngày</option>
									</select>
								</div>

								<!-- Nhập năm -->
								<div class="col-md-auto d-none" id="chonNam">
									<label class="form-label fw-semibold">Từ năm</label> <input
										type="number" class="form-control mb-2" name="namBatDau"
										placeholder="Năm bắt đầu"> <label
										class="form-label fw-semibold">Đến năm</label> <input
										type="number" class="form-control" name="namKetThuc"
										placeholder="Năm kết thúc">
								</div>

								<!-- Nhập tháng -->
								<div class="col-md-auto d-none" id="chonThang">
									<label class="form-label fw-semibold">Năm</label> <input
										type="number" class="form-control" name="namThang"
										placeholder="Ví dụ: 2025">
								</div>

								<!-- Nhập ngày -->
								<div class="col-md-auto d-none" id="chonNgay">
									<label class="form-label fw-semibold">Từ ngày</label> <input
										type="date" class="form-control mb-2" name="ngayBatDau">
									<label class="form-label fw-semibold">Đến ngày</label> <input
										type="date" class="form-control" name="ngayKetThuc">
								</div>

								<!-- Nút xem -->
								<div class="col-md-auto">
									<button type="submit" class="btn btn-primary mt-3">Xem
										thống kê</button>
								</div>
							</form>

						</div>
					</div>


					<!-- ==================== BẢNG THỐNG KÊ ==================== -->
					<div class="row g-4">
						<div class="col-md-6">
							<div class="card shadow-sm">
								<div class="card-header fw-bold text-primary">📅 Số bài
									đăng theo thời gian</div>
								<div class="card-body">
									<table class="table table-bordered table-striped align-middle">
										<thead class="table-primary">
											<tr>
												<th>${row }</th>
												<th>Số bài viết</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="item" items="${tkBaiTheoThoiGian}">
												<tr>
													<td>${item.thoiGian}</td>
													<td>${item.soBai}</td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
						</div>

						<div class="col-md-6">
							<div class="card shadow-sm">
								<div class="card-header fw-bold text-primary">👤 Số tài
									khoản theo thời gian</div>
								<div class="card-body">
									<table class="table table-bordered table-striped align-middle">
										<thead class="table-primary">
											<tr>
												<th>${row }</th>
												<th>Số tài khoản đăng ký</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="item" items="${tkTaiKhoanTheoThoiGian}">
												<tr>
													<td>${item.thoiGian}</td>
													<td>${item.soTaiKhoan}</td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
						</div>

						<div class="col-md-6">
							<div class="card shadow-sm">
								<div class="card-header fw-bold text-primary">🏷️ Số bài
									đăng theo danh mục</div>
								<div class="card-body">
									<table class="table table-bordered table-striped align-middle">
										<thead class="table-primary">
											<tr>
												<th>Danh mục</th>
												<th>Số bài viết</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="item" items="${tkBaiTheoDanhMuc}">
												<tr>
													<td>${item.tenDanhMuc}</td>
													<td>${item.soBai}</td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
						</div>

						<div class="col-md-6">
							<div class="card shadow-sm">
								<div class="card-header fw-bold text-primary">✍️ Số bài
									đăng theo người dùng</div>
								<div class="card-body">
									<table class="table table-bordered table-striped align-middle">
										<thead class="table-primary">
											<tr>
												<th>Người dùng</th>
												<th>Số bài viết</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="item" items="${tkBaiTheoUser}">
												<tr>
													<td>${item.tenUser}</td>
													<td>${item.soBai}</td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>


	<script>
		function hienTruongNhap() {
			const loai = document.getElementById("loaiThongKe").value;
			document.getElementById("chonNam").classList.add("d-none");
			document.getElementById("chonThang").classList.add("d-none");
			document.getElementById("chonNgay").classList.add("d-none");

			if (loai === "nam") {
				document.getElementById("chonNam").classList.remove("d-none");
			} else if (loai === "thang") {
				document.getElementById("chonThang").classList.remove("d-none");
			} else if (loai === "ngay") {
				document.getElementById("chonNgay").classList.remove("d-none");
			}
		}
	</script>

</body>
</html>
