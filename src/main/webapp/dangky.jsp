<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<title>Tin tức</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">
<style type="text/css">
body {
	background: linear-gradient(180deg, #ff9966, #ff5e62);
	min-height: 100vh;
	
}
</style>
</head>
<body>
	
	<div class="container mt-5 card" style="max-width: 400px;">
		<h3 class="text-center mb-4 mt-4">Đăng Ký</h3>
		<form action="DangKyController" method="post">
			<div class="mb-3">
				<label for="fullname" class="form-label">Họ và tên:*</label> <input
					type="text" class="form-control" id="fullname" name="full_name"
					placeholder="Nhập họ và tên" required>
			</div>
			
			<div class="mb-3">
				<label for="emailLogin" class="form-label">Email:*</label> <input
					type="email" class="form-control" id="emailLogin" name="email"
					placeholder="Nhập email" required>
			</div>

			<div class="mb-3">
				<label for="passwordLogin" class="form-label">Mật khẩu:*</label> <input
					type="password" class="form-control" id="password"
					name="password" placeholder="Nhập mật khẩu" required>
			</div>
			
			<div class="mb-3">
				<label for="againpasswordLogin" class="form-label">Nhập lại mật khẩu:*</label> <input
					type="password" class="form-control" id="againpasswordLogin"
					name="againpassword" placeholder="Nhập lại mật khẩu" required>
			</div>

			<button type="submit" class="btn btn-primary mt-3 mb-1 w-100">Đăng
				Ký</button>
			<div style="margin-top: 8px; margin-bottom:10px; text-align: center; font-size: 16px;">
				Đã có tài khoản? <a href="DangNhapController"
					style="color: #007bff; font-weight: 600; text-decoration: none;">Đăng nhập</a>
			</div>

		</form>
	</div>


	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
	<link rel="stylesheet"
		href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
</body>
</html>
