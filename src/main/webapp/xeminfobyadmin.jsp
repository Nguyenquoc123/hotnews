<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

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

.card {
	max-width: 700px;
	margin: 50px auto;
	border-radius: 15px;
}

.avatar {
	width: 120px;
	height: 120px;
	border-radius: 50%;
	object-fit: cover;
	border: 3px solid #dee2e6;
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
				<div class="card shadow">
					<div class="card-body">
						<div
							class="d-flex justify-content-between align-items-center mb-4">
							<h4 class="text-primary mb-0">
								<i class="bi bi-person-circle"></i> Thông tin người dùng
							</h4>
							<a href="KhachHangController" class="btn btn-outline-secondary">
								<i class="bi bi-arrow-left"></i> Quay lại
							</a>
						</div>

						<!-- Ảnh đại diện -->
						<div class="text-center mb-4">
							<c:choose>
								<c:when test="${not empty u.getAvatar()}">
									<img src="${u.getAvatar()}" alt="Avatar"
										class="avatar shadow-sm">
								</c:when>
								<c:otherwise>
									<img src="https://th.bing.com/th/id/OIP.8BMDCz1aCiyD6rVRYuaw_QHaD4?w=287&h=180&c=7&r=0&o=7&cb=12&pid=1.7&rm=3" alt="No avatar"
										class="avatar shadow-sm">
								</c:otherwise>
							</c:choose>
						</div>

						<!-- Bảng thông tin -->
						<table class="table table-bordered align-middle">
							<tbody>
								<tr>
									<th style="width: 30%;">ID</th>
									<td>${u.getId()}</td>
								</tr>
								<tr>
									<th>Họ và tên</th>
									<td>${u.getFullname()}</td>
								</tr>
								<tr>
									<th>Email</th>
									<td>${u.getEmail()}</td>
								</tr>
								<tr>
									<th>Vai trò</th>
									<td><c:choose>
											<c:when test="${u.getRole() eq 'admin'}">
												<span class="badge bg-danger">Admin</span>
											</c:when>
											<c:when test="${u.getRole() eq 'editor'}">
												<span class="badge bg-warning text-dark">Nhà sáng tạo</span>
											</c:when>
											<c:otherwise>
												<span class="badge bg-secondary">Người dùng</span>
											</c:otherwise>
										</c:choose></td>
								</tr>
								<tr>
									<th>Trạng thái</th>
									<td><c:choose>
											<c:when test="${u.getStatus() == 1}">
												<span class="badge bg-success">Hoạt động</span>
											</c:when>
											<c:otherwise>
												<span class="badge bg-danger">Bị khóa</span>
											</c:otherwise>
										</c:choose></td>
								</tr>
								<tr>
									<th>Ngày tạo</th>
									<td><fmt:formatDate value="${u.getCreatedate()}"
											pattern="dd/MM/yyyy HH:mm:ss" /></td>
								</tr>
							</tbody>
						</table>

						<div class="text-center mt-4">
							<a href="KhachHangController?action=editUser&id=${u.getId()}"
								class="btn btn-warning me-2"> <i class="bi bi-pencil"></i>
								Sửa
							</a>

							<c:choose>
								<c:when test="${user.getStatus() == 1}">
									<a href="KhachHangController?action=lock&id=${u.getId()}"
										class="btn btn-outline-danger me-2"> <i class="bi bi-lock"></i>
										Khóa
									</a>
								</c:when>
								<c:otherwise>
									<a href="KhachHangController?action=unlock&id=${u.getId()}"
										class="btn btn-outline-success me-2"> <i
										class="bi bi-unlock"></i> Mở khóa
									</a>
								</c:otherwise>
							</c:choose>

							<a href="KhachHangController?action=viewinfo&id=${u.getId() }&xoa=${u.getId()}"
								class="btn btn-danger"> <i class="bi bi-trash"></i> Xóa
							</a>
						</div>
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
				<a href="KhachHangController?action=viewinfo&id=${u.getId() }" class="btn btn-secondary"
					style="width: 100px;">Hủy</a> <a style="width: 100px;"
					href="KhachHangController?delete=${param.xoa}"
					class="btn btn-danger">Xác nhận</a>
			</div>
		</div>
	</div>
</body>
</html>
