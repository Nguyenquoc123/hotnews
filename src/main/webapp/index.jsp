<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>

<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<title>Trang chủ Tin tức</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">

<style>
body {
	background: white;
	min-height: 100vh;
}

/* Card */
.news-card {
	/* border-radius: 16px; */
	overflow: hidden;
	box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
	background-color: rgba(255,255,255,0.9);
	transition: transform 0.2s ease-in-out;
}
.news-card:hover { transform: translateY(-5px); }

.news-img {
	height: 180px;
	object-fit: cover;
	width: 100%;
}

.card-title {
	display: -webkit-box;
	-webkit-line-clamp: 2;
	-webkit-box-orient: vertical;
	overflow: hidden;
	min-height: 2.3em;
}

.category {
	color: #555;
	font-size: 0.85rem;
	font-weight: 600;
}
</style>
</head>

<body>

<c:import url="menu.jsp"></c:import>

<div class="container py-4">

	
	<div class="row g-4 mt-1">

		<c:forEach var="news" items="${dsNews}">
			
				<div class="col-lg-3 col-md-6">
					<a href="XemChiTietNewsController?slug=${news.slug}&postId=${news.postId}"
						class="text-decoration-none text-dark">

						<div class="card news-card">
							<img src="${news.thumnail}" class="news-img">

							<div class="card-body">
								<div class="category">${news.namecategory}</div>
								<h6 class="card-title">${news.title}</h6>
							</div>

							<div class="card-footer d-flex justify-content-between align-items-center bg-white">
								<small>${news.fullname}</small>
								<div>
									<a href="LikeController?typeLike=post&postId=${news.postId}" class="text-decoration-none">
										<c:choose>
											<c:when test="${news.like}">
												<i class="bi bi-hand-thumbs-up-fill text-primary"></i>
											</c:when>
											<c:otherwise>
												<i class="bi bi-hand-thumbs-up"></i>
											</c:otherwise>
										</c:choose>
									</a>
								</div>
							</div>

						</div>

					</a>
				</div>

		</c:forEach>

	</div>


</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
