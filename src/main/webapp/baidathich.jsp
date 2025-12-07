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
	background: white;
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
		<h3 class="my-3 border-bottom">Bài viết đã thích</h3>
		<div class="row g-4 pt-3">
			<c:forEach var="news" items="${dsNews }">
				<!-- Card 1 -->
				<div class="col-lg-3 col-md-6 ">
					<a href="XemChiTietNewsController?slug=${news.getSlug()}"
						style="cursor: pointer; text-decoration: none;">

						<div class="card news-card">
							<img src="${news.getThumnail() }" class="news-img" alt="news">
							<div class="card-body bg-white">
								<div class="category ">${news.getNamecategory() }</div>
								<h6 class="card-title mt-1">${news.getTitle() }</h6>
							</div>
							<div
								class="card-footer bg-white d-flex justify-content-between align-items-center">
								<small>${news.getFullname() }</small>
								<div>
									<a href="LikeController?typeLike=post&postId=${news.getPostId() }" class="like-btn text-decoration-none"> <c:choose>
											<c:when test="${news.isLike()}">
												<i class="bi bi-hand-thumbs-up-fill text-primary"></i>
											</c:when>
											<c:otherwise>
												<i class="bi bi-hand-thumbs-up"></i>
											</c:otherwise>
										</c:choose>
									</a>

									<button class="icon-btn">
										<i class="bi bi-share"></i>
									</button>
								</div>
							</div>
						</div>
					</a>

				</div>
			</c:forEach>


		</div>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
	<link rel="stylesheet"
		href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
</body>
</html>
