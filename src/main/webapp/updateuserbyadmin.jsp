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
</style>
</head>
<body>

	<div class="container-fluid">
		<div class="row">

			<!-- 🧭 Cột trái: menu -->
			<%@include file="menuadmin.jsp"%>

			<!-- 📋 Cột giữa: nội dung chính -->
			<div class="col-10 content" id="main-content" style="max-width: 700px; margin: 0 auto;">
				<div class="card shadow-sm">
					<div class="card-header bg-primary text-white">
						<h5 class="mb-0">Chỉnh sửa tài khoản người dùng</h5>
					</div>
					<div class="card-body">
						<form action="KhachHangController" method="post"
							enctype="multipart/form-data">
							<input name="img" value="${u.getAvatar() }" style="display: none;" >

							<div class="row mb-3">
								<input name="id" value="${u.getId() }" style="display: none;">
								<div class="col-md-6">
									<label for="full_name" class="form-label">Họ và tên</label> <input
										type="text" class="form-control" id="full_name"
										name="fullname" value="${u.getFullname() }" required>
								</div>
								<div class="col-md-6">
									<label for="email" class="form-label">Email</label> <input
										type="email" class="form-control" id="email" name="email" value="${u.getEmail() }"
										required>
								</div>
							</div>

							<div class="row mb-3">
								<div class="col-md-6">
									<label for="password" class="form-label">Mật khẩu</label> <input
										type="password" class="form-control" id="password"
										name="password" value="${u.getPassword() }" required>
								</div>
								<div class="col-md-6">
									<label for="role" class="form-label">Vai trò</label> <select
										class="form-select" id="role" name="role" required>
										<option value="">-- Chọn vai trò --</option>
										<option value="admin" <c:if test="${'admin' == u.getRole()}">selected</c:if>>Admin</option>
										<option value="editor" <c:if test="${'editor' == u.getRole()}">selected</c:if>>Nhà sáng tạo</option>
										<option value="user" <c:if test="${'user' == u.getRole()}">selected</c:if>>User</option>
									</select>
								</div>
							</div>

							<div class="row mb-3">
								<div class="col-md-6">
									<label for="status" class="form-label">Trạng thái</label> <select
										class="form-select" id="status" name="status">
										<option value="1" <c:if test="${u.getStatus() == 1}">selected</c:if>>Hoạt động</option>
										<option value="2" <c:if test="${u.getStatus() == -1}">selected</c:if>>Bị khóa</option>
									</select>
								</div>
								<div class="col-md-6">
									<label for="avatar" class="form-label">Ảnh đại diện</label> <input
										type="file" class="form-control" id="avatar" name="avatarFile"
										accept="image/*">
								</div>
							</div>

							<div class="text-end mt-5 mb-3">
								<button type="submit" name="actionSubmit" value="updateUser" class="btn btn-success">Lưu lại</button>
								<a href="KhachHangController" class="btn btn-secondary">Quay
									lại</a>
							</div>
						</form>
					</div>
				</div>
			</div>
		</div>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
