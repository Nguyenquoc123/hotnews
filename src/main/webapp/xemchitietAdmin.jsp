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

.article-container {
	margin: 50px auto;
}

.card {
	border-radius: 16px;
	overflow: hidden;
}

.card-body {
	background: rgba(255, 255, 255, 0.95);
}

.article-content {
	line-height: 1.8;
	font-size: 1.05rem;
}

/* 🎨 Định dạng ảnh trong nội dung */
.article-content img {
	display: block;
	max-width: 100%;
	height: auto;
	border-radius: 12px;
	margin: 25px auto; /* căn giữa ảnh */
	box-shadow: 0 4px 10px rgba(0, 0, 0, 0.2); /* tạo độ nổi cho ảnh */
	transition: transform 0.3s ease, box-shadow 0.3s ease;
}

.article-content img:hover {
	transform: scale(1.03); /* phóng nhẹ khi rê chuột */
	box-shadow: 0 6px 14px rgba(0, 0, 0, 0.25);
}

/* Căn giữa ảnh nếu có caption */
figure {
	text-align: center;
	margin: 25px auto;
}

figure img {
	margin-bottom: 10px;
}

figure figcaption {
	font-style: italic;
	font-size: 0.9rem;
	color: #666;
}

.card-footer {
	background: rgba(255, 255, 255, 0.9);
}

@media ( max-width : 768px) {
	.article-container {
		margin: 30px 10px;
	}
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
			<div class="card shadow-sm">
			<div class="card-body">
				<h2 class="card-title text-primary mb-3">${news.title}</h2>
				<p class="text-muted mb-2">
					<strong>Tác giả:</strong> ${news.fullname} &nbsp;|&nbsp; <strong>Ngày
						đăng:</strong> ${news.createat}
				</p>
				<hr>

				<div class="article-content">
					<c:out value="${news.content}" escapeXml="false" />
				</div>
			</div>

			<div
				class="card-footer d-flex justify-content-between align-items-center">
				<a href="LikeController?typeLike=post&postId=${news.getPostId() }"
					class="like-btn text-decoration-none"> <c:choose>
						<c:when test="${news.isLike()}">
							<i class="bi bi-hand-thumbs-up-fill fs-4 text-primary"></i>
						</c:when>
						<c:otherwise>
							<i class="bi fs-4 bi-hand-thumbs-up"></i>
						</c:otherwise>
					</c:choose>
				</a> <a href="NewsController" class="btn btn-outline-primary"> <i
					class="bi bi-arrow-left"></i> Quay lại danh sách
				</a>
			</div>



		</div>
			</div>
		</div>
	</div>


</body>
</html>
