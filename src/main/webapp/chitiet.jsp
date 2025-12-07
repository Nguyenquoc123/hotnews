<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>${baiviet.tieuDe}</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">

<style>
body {
	background: white;
	min-height: 100vh;
	font-family: "Segoe UI", sans-serif;
}

.article-container {
	margin: 50px auto;
}

.card {
	/* border-radius: 16px; */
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
	<c:import url="menu.jsp"></c:import>

	<div class="container article-container">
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
				class="card-footer d-flex justify-content-between align-items-center border-bottom border-light-subtle">
				<a href="LikeController?typeLike=post&postId=${news.getPostId() }"
					class="like-btn text-decoration-none"> <c:choose>
						<c:when test="${news.isLike()}">
							<i class="bi bi-hand-thumbs-up-fill fs-4 text-primary"></i>
						</c:when>
						<c:otherwise>
							<i class="bi fs-4 bi-hand-thumbs-up"></i>
						</c:otherwise>
					</c:choose>
				</a>
				<button class="btn btn-outline-primary" onclick="history.back()">
					<i class="bi bi-arrow-left"></i> Quay lại
				</button>
			</div>

			<!-- 🗨️ Khu vực bình luận -->
			<div class="mt-3 p-2" id="comment-section">
				<h5 class="text-dark">Bình luận (${fn:length(dscomment)})</h5>

				<!-- Nếu chưa có bình luận -->
				<c:if test="${empty dscomment}">
					<p class="text-dark">Chưa có bình luận nào. Hãy là người đầu
						tiên!</p>
				</c:if>

				<!-- Form thêm bình luận -->
				<div class="card mt-4 shadow-sm">
					<div class="card-body">
						<form action="XemChiTietNewsController" method="post">
							<input type="hidden" name="postId" value="${news.getPostId()}">
							<input type="hidden" name="slug" value="${news.getSlug()}">
							<div class="mb-3">
								<textarea name="content" class="form-control" rows="3"
									placeholder="Viết bình luận..." required></textarea>
							</div>
							<button type="submit" name="action" value="addComment"
								class="btn btn-primary float-end">
								<i class="bi bi-send"></i> Gửi bình luận
							</button>
						</form>
					</div>
				</div>
				<!-- Danh sách bình luận -->
				<c:forEach var="cmt" items="${dscomment}">
					<div
						class="d-flex bg-white p-3 rounded shadow-sm mb-3 position-relative">

						<!-- Avatar -->
						<img src="${cmt.getAvatar()}" class="rounded-circle me-3"
							width="45" height="45" alt="avatar">

						<!-- Thông tin bình luận -->
						<div class="flex-grow-1">
							<strong>${cmt.getFullname()}</strong> <small class="text-muted">
								• ${cmt.getCreateAt()}</small>
							<p class="mb-1 mt-1">${cmt.getContent()}</p>
						</div>

						<!-- Icon 3 chấm + menu chức năng -->
						<div class="dropdown ms-2">
							<button class="btn btn-sm btn-light" data-bs-toggle="dropdown">
								<i class="bi bi-three-dots-vertical"></i>
							</button>

							<ul class="dropdown-menu dropdown-menu-end">
								<li><a class="dropdown-item"
									href="ReportCommentController?commentId=${cmt.getCommentId()}">
										<i class="bi bi-flag"></i> Báo cáo
								</a></li>

								<li><a class="dropdown-item text-danger"
									href="DeleteCommentController?commentId=${cmt.getCommentId()}">
										<i class="bi bi-trash"></i> Xóa bình luận
								</a></li>
							</ul>
						</div>

					</div>
				</c:forEach>



			</div>


		</div>


	</div>
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
	<link rel="stylesheet"
		href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
</body>
</html>
