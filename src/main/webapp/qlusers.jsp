<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Quản lý người dùng</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css"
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
</style>
</head>
<body class="bg-light">
	<div class="container-fluid">
		<div class="row">

			<!-- 🧭 Cột trái: menu -->
			<%@include file="menuadmin.jsp"%>

			<!-- 📋 Cột giữa: nội dung chính -->
			<div class="col-10 content" id="main-content">
				<!-- Tiêu đề -->
				<div class="d-flex justify-content-between align-items-center mb-4">
					<h3 class="fw-bold text-primary">Quản lý người dùng</h3>
					<a href="KhachHangController?action=addUser"
						class="btn btn-success"> <i class="bi bi-person-plus"></i>
						Thêm người dùng
					</a>
				</div>

				<!-- Thanh tìm kiếm và lọc -->
				<form action="KhachHangController" method="get" class="row g-2 mb-3">
					<input type="hidden" name="action" value="search" />

					<div class="col-md-6">
						<input type="text" name="keyword" value="${param.keyword}"
							class="form-control" placeholder="Tìm theo tên hoặc email...">
					</div>

					<div class="col-md-4">
						<select name="status" class="form-select">
							<option value="">-- Tất cả trạng thái --</option>
							<option value="active" ${param.status eq 'active' ? 'selected' : ''}>Hoạt
								động</option>
							<option value="block" ${param.status eq 'block' ? 'selected' : ''}>Bị
								khóa</option>
						</select>
					</div>

					<div class="col-md-2 d-grid">
						<button type="submit" class="btn btn-primary">
							<i class="bi bi-search"></i> Tìm kiếm
						</button>
					</div>
				</form>



				<!-- Bảng người dùng -->
				<div class="card shadow-sm">
					<div class="card-body">
						<table class="table table-bordered table-hover align-middle">
							<thead class="table-primary text-center">
								<tr>
									<th>Id</th>
									<th>Họ và tên</th>
									<th>Email</th>
									<th>Vai trò</th>
									<th>Trạng thái</th>
									<th>Thao tác</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach var="u" items="${dsUser}">
									<tr>
										<td class="text-center">${u.getId()}</td>
										<td>${u.getFullname()}</td>
										<td>${u.getEmail()}</td>
										<td class="text-center"><c:choose>
												<c:when test="${u.getRole() eq 'admin'}">
													<span class="badge bg-danger">Admin</span>
												</c:when>
												<c:when test="${u.getRole() eq 'editor'}">
													<span class="badge bg-warning">Nhà sáng tạo</span>
												</c:when>
												<c:otherwise>
													<span class="badge bg-secondary">Người dùng</span>
												</c:otherwise>
											</c:choose></td>
										<td class="text-center"><c:choose>
												<c:when test="${u.status == 1}">
													<span class="badge bg-success">Hoạt động</span>
												</c:when>
												<c:otherwise>
													<span class="badge bg-danger">Bị khóa</span>
												</c:otherwise>
											</c:choose></td>
										<td class="text-center">
										<a
											href="KhachHangController?action=viewinfo&id=${u.getId()}"
											class="btn btn-primary btn-sm">Xem</a>
										<a
											href="KhachHangController?action=editUser&id=${u.getId()}"
											class="btn btn-warning btn-sm"> <i class="bi bi-pencil"></i>
												Sửa
										</a> <a href="KhachHangController?xoa=${u.getId()}"
											class="btn btn-danger btn-sm"> <i class="bi bi-trash"></i>
												Xóa
										</a> <c:choose>
												<c:when test="${u.getStatus() == 1}">
													<a href="KhachHangController?action=lock&id=${u.getId()}"
														class="btn btn-outline-danger btn-sm"> <i
														class="bi bi-lock"></i> Khóa
													</a>
												</c:when>
												<c:otherwise>
													<a href="KhachHangController?action=unlock&id=${u.getId()}"
														class="btn btn-outline-success btn-sm"> <i
														class="bi bi-unlock"></i> Mở khóa
													</a>
												</c:otherwise>
											</c:choose></td>
									</tr>


								</c:forEach>

								<c:if test="${empty dsUser}">
									<tr>
										<td colspan="6" class="text-center text-muted py-4">Không
											có người dùng nào.</td>
									</tr>
								</c:if>
							</tbody>
						</table>
					</div>
				</div>
			</div>

		</div>



	</div>

	<div
		class="position-fixed top-0 start-0 w-100 h-100 d-flex justify-content-center align-items-center"
		style="background-color: rgba(0,0,0,0.5); display: ${empty param.xoa ? 'none' : 'flex' } !important;;">

		<div class="bg-white p-4 rounded shadow text-center"
			style="width: 350px;">
			<h5 class="mb-3">Xác nhận xóa</h5>
			<p class="mb-4">Bạn chắc chắn muốn xóa người dùng này không?</p>

			<div class="d-flex justify-content-between">
				<a href="KhachHangController" class="btn btn-secondary"
					style="width: 100px;">Hủy</a> <a style="width: 100px;"
					href="KhachHangController?delete=${param.xoa}"
					class="btn btn-danger">Xác nhận</a>
			</div>
		</div>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
