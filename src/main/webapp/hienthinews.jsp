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
<style>
body {
	background: linear-gradient(180deg, #ff9966, #ff5e62);
	min-height: 100vh;
}

.news-card {
	border-radius: 16px;
	overflow: hidden;
	box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
	background-color: rgba(255, 255, 255, 0.9);
	transition: transform 0.2s ease-in-out;
}

.news-card:hover {
	transform: translateY(-5px);
}

.news-img {
	height: 180px;
	object-fit: cover;
	width: 100%;
}

.category {
	font-size: 0.85rem;
	color: #888;
}

.card-title {
	display: -webkit-box;
	-webkit-line-clamp: 2; /* Giới hạn hiển thị 2 dòng */
	-webkit-box-orient: vertical;
	overflow: hidden;
	text-overflow: ellipsis;
	min-height: 2em; /* đảm bảo chiều cao đồng đều */
}

.card-footer {
	background: transparent;
	border-top: none;
	font-size: 0.9rem;
	color: #555;
}

.icon-btn {
	border: none;
	background: transparent;
	color: #555;
}

.icon-btn:hover {
	color: #000;
}
</style>
</head>
<body>

	<%@include file='menu.jsp'%>

	<div class="container">
		<div class="row py-3 bg-white mt-3 rounded-3">
			<div class="col-3">
				<a href="NewsController?add=true" class="btn btn-primary">Thêm
					bài báo mới</a>
			</div>
			<div class="col-5">
				<form class="d-flex align-items-center" method="get"
					action="NewsController">
					<input class="form-control me-2" type="search"
						placeholder="Tìm kiếm" name="search">
					<button class="btn btn-primary" name="action" type="submit"
						style="height: 38px; width: 140px;" value="search">Tìm
						kiếm</button>
				</form>
			</div>
		</div>


		<div class="row g-4 pt-3">
			<c:forEach var="news" items="${dsNews }">
				<!-- Card 1 -->
				<div class="col-sm-6  col-md-4 col-lg-3">
					<a href="XemChiTietNewsController?slug=${news.getSlug()}&postId=${news.getPostId()}"
						style="cursor: pointer; text-decoration: none;">

						<div class="card news-card">
							<img src="${news.getThumnail() }" class="news-img" alt="news">
							<div class="card-body bg-white">
								<div class="category ">${news.getNamecategory() }</div>
								<h6 class="card-title mt-1">${news.getTitle() }</h6>
							</div>
							<div
								class="card-footer bg-white d-flex justify-content-between align-items-center">
								<c:choose>
									<c:when test="${news.getStatus() == 'Đang chờ duyệt'}">
										<span class="badge bg-warning text-dark">${news.getStatus()}</span>
									</c:when>
									<c:when test="${news.getStatus() == 'Đã duyệt'}">
										<span class="badge bg-success">${news.getStatus()}</span>
									</c:when>
									<c:otherwise>
										<span class="badge bg-danger">${news.getStatus()}</span>
									</c:otherwise>
								</c:choose>

							</div>
							<div
								class="card-footer bg-white d-flex justify-content-between align-items-center">
								<a
									href="NewsController?update=true&post_id=${news.getPostId() }"
									class="btn btn-warning">Sửa</a>
								<a href="NewsController?xoa=${news.getPostId() }" class="btn btn-danger">Xóa</a>
							</div>

						</div>
					</a>

				</div>
			</c:forEach>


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

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
	<link rel="stylesheet"
		href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
</body>
</html>
