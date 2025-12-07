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
			<div class="col-10 content" id="main-content">

    <!-- 🔍 Thanh công cụ -->
    <div class="d-flex justify-content-between align-items-center mb-4">
        <a class="btn btn-primary" href="CategoryController?action=add">
            <i class="bi bi-plus-circle"></i> Thêm danh mục
        </a>

        <form action="CategoryController" method="get" class="d-flex justify-content-end">
    <input type="text" 
           name="keyword" 
           class="form-control me-2"
           placeholder="Tìm theo tên..." 
           value="${param.keyword}"
           style="max-width: 250px; height: 35px; font-size: 14px; padding: 4px 8px;">
    <button type="submit" class="btn btn-outline-success" style="height: 35px; font-size: 14px;"  >
        <i class="bi bi-search"></i> Tìm
    </button>
</form>


    </div>

    <!-- 📋 Bảng danh mục -->
    <table class="table table-bordered table-hover align-middle">
        <thead class="table-primary text-center">
            <tr>
                <th width="10%">ID</th>
                <th width="30%">Tên danh mục</th>
                <th width="35%">Tên hiển thị URL</th>
                
                <th width="20%">Hành động</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="dm" items="${danhmuc}">
                <tr>
                    <td class="text-center">${dm.id}</td>
                    <td>${dm.name}</td>
                    <td>${dm.slug}</td>
                    
                    <td class="text-center">
                        <a href="CategoryController?action=update&id=${dm.id}" class="btn btn-warning btn-sm">
                            <i class="bi bi-pencil-square"></i> Sửa
                        </a>
                        <a href="CategoryController?xoa=${dm.id}" class="btn btn-danger btn-sm">
                            <i class="bi bi-trash"></i> Xóa
                        </a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

				<div
					class="position-fixed top-0 start-0 w-100 h-100 d-flex justify-content-center align-items-center"
					style="background-color: rgba(0,0,0,0.5); display: ${empty param.xoa ? 'none' : 'flex' } !important;;">

					<div class="bg-white p-4 rounded shadow text-center"
						style="width: 350px;">
						<h5 class="mb-3">Xác nhận xóa</h5>
						<p class="mb-4">Bạn chắc chắn muốn xóa danh mục này không?</p>

						<div class="d-flex justify-content-between">
							<a href="CategoryController" class="btn btn-secondary" style="width: 100px;">Hủy</a> 
							<a style="width: 100px;"
								href="CategoryController?action=delete&id=${param.xoa}"
								class="btn btn-danger">Xác nhận</a>
						</div>
					</div>
				</div>


			</div>
		</div>
	</div>


</body>
</html>
