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
				<div class="d-flex justify-content-between align-items-center mb-4">
					<h3 class="fw-bold text-primary">📑 Quản lý bài báo</h3>
					<a href="NewsController?add=true" class="btn btn-success"> <i
						class="bi bi-plus-circle"></i> Thêm bài báo
					</a>
				</div>

				<!-- Thanh tìm kiếm -->
				<form action="NewsController" method="get" class="mb-3">
					<div class="input-group">
						<input type="text" name="search" class="form-control"
							placeholder="Tìm theo tiêu đề hoặc tác giả..."
							value="${param.search}">
						<button class="btn btn-outline-primary" type="submit">
							<i class="bi bi-search"></i> Tìm kiếm
						</button>
					</div>
				</form>

				<!-- Bảng danh sách bài báo -->
<div class="card shadow-sm">
	<div class="card-body p-0">
		<table class="table table-hover table-bordered mb-0 align-middle text-center">
			<thead class="table-primary">
				<tr>
					<th>Id</th>
					<th>Tiêu đề</th>
					<th>Tác giả</th>
					<th>Danh mục</th>
					<th>Trạng thái</th>
					<th>Thao tác</th>
				</tr>
			</thead>
			<tbody>
				<c:choose>
					<c:when test="${not empty dsNews}">
						<c:forEach var="news" items="${dsNews}">
							<tr>
								<td>${news.getPostId()}</td>
								<td class="text-start">${news.getTitle()}</td>
								<td>${news.getFullname()}</td>
								<td>${news.getNamecategory()}</td>
								<td>
									<c:choose>
										<c:when test="${news.getStatus() eq 'Đã duyệt'}">
											<span class="badge bg-success">Đã duyệt</span>
										</c:when>
										<c:when test="${news.getStatus() eq 'Đang chờ duyệt'}">
											<span class="badge bg-warning text-dark">Đang chờ duyệt</span>
										</c:when>
										<c:otherwise>
											<span class="badge bg-secondary">Ẩn</span>
										</c:otherwise>
									</c:choose>
								</td>
								<td>
									<div class="d-flex justify-content-center gap-2">
										<a href="XemChiTietNewsController?slug=${news.getSlug()}"
											class="btn btn-primary btn-sm">
											<i class="bi bi-eye"></i> Xem
										</a>
										<a href="NewsController?update=true&post_id=${news.getPostId()}"
											class="btn btn-warning btn-sm">
											<i class="bi bi-pencil-square"></i> Sửa
										</a>
										<a href="NewsController?xoa=${news.getPostId()}"
											class="btn btn-danger btn-sm">
											<i class="bi bi-trash"></i> Xóa
										</a>
										<c:if test="${news.getStatus() eq 'Đang chờ duyệt'}">
											<a href="NewsController?duyet=${news.getPostId()}"
												class="btn btn-success btn-sm">
												<i class="bi bi-check-circle"></i> Duyệt
											</a>
										</c:if>
									</div>
								</td>
							</tr>
						</c:forEach>
					</c:when>
					<c:otherwise>
						<tr>
							<td colspan="7" class="text-muted py-3">Không có bài báo nào được tìm thấy.</td>
						</tr>
					</c:otherwise>
				</c:choose>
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
			<p class="mb-4">Bạn chắc chắn muốn xóa bài báo này không?</p>

			<div class="d-flex justify-content-between">
				<a href="NewsController" class="btn btn-secondary"
					style="width: 100px;">Hủy</a> <a style="width: 100px;"
					href="NewsController?delete=${param.xoa}"
					class="btn btn-danger">Xác nhận</a>
			</div>
		</div>
	</div>

</body>
</html>
