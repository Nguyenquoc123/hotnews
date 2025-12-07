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


			<div 
				class="container border mt-4" style="max-width: 400px; max-height: 320px;">
				<h4 class="my-3 text-center fw-bold">Thêm danh mục mới</h4>

				<form action="CategoryController" method="post">
					<input style="display: none;" name="action" value="update">
					<input style="display: none;" name="id" value="${id }">
					<div class="mb-3">
						<label for="tenDanhMuc" class="form-label fw-semibold">Tên
							danh mục: *</label> <input type="text" class="form-control" id="tenDanhMuc"
							name="tenDanhMuc" placeholder="Nhập tên danh mục" value="${tenDanhMuc }" required>
					</div>

					<div class="mb-3">
						<label for="slug" class="form-label fw-semibold">Tên
							hiển thị URL: *</label> <input type="text" class="form-control" id="slug"
							name="slug" placeholder="ví dụ: thoi-su" value="${slug }" required>
					</div>

					<div class="my-4 text-center ">
						<a href="CategoryController" class="btn btn-success px-4" style="width: 170px;">Trở
							lại</a>
						<button type="submit" class="btn btn-primary px-4 ms-2" style="width: 170px;">Lưu lại</button>
					</div>
				</form>
			</div>

		</div>



	</div>
	</div>


</body>
</html>
