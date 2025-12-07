<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<title>Thêm bài báo mới</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">
<script
	src="https://cdn.ckeditor.com/ckeditor5/41.3.1/classic/ckeditor.js"></script>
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
<body class="bg-light">

	<div class="container-fluid">
		<div class="row">

			<!-- 🧭 Cột trái: menu -->
			<%@include file="menuadmin.jsp"%>

			<!-- 📋 Cột giữa: nội dung chính -->
			<div class="col-10 content" id="main-content">
				<div class="card shadow-sm border-0">
					<div class="card-header bg-dark text-white">
						<h4 class="mb-0">📰 Chỉnh sửa bài báo</h4>
					</div>
					<div class="card-body p-4">
						<form action="NewsController" method="post"
							enctype="multipart/form-data">
							<input style="display: none;" name="post_id"
								value="${postUpdate.getPostId() }"> <input
								style="display: none;" name="thumnailOld"
								value="${postUpdate.getThumnail() }">
							<!-- Tiêu đề -->
							<div class="mb-3">
								<label for="title" class="form-label fw-bold">Tiêu đề
									bài báo</label> <input type="text" class="form-control" id="title"
									name="tieude" placeholder="Nhập tiêu đề..."
									value="${postUpdate.title }" required>
							</div>

							<!-- Danh mục -->
							<div class="mb-3">
								<label for="title" class="form-label fw-bold">Danh muc
									bài báo</label> <select class="form-select w-100 me-3" name="danhmuc">
									<option selected disabled>Chọn danh mục</option>
									<c:forEach var="dm" items="${danhmuc }">
										<option value="${dm.getId() }"
											<c:if test="${dm.getId() == postUpdate.getCategoryId()}">selected</c:if>>
											${dm.getName() }</option>
									</c:forEach>
								</select>
							</div>

							<!-- Thumbnail -->
							<div class="mb-3">
								<label for="thumbnail" class="form-label fw-bold">Ảnh
									thumbnail</label> <input type="file" class="form-control"
									id="thumbnail" name="thumbnail" accept="image/*">
							</div>

							<!-- Nội dung -->
							<div class="mb-4">
								<label for="editor" class="form-label fw-bold">Nội dung
									bài báo</label>
								<textarea name="noidung" id="editor" rows="8">${postUpdate.content}</textarea>
							</div>

							<!-- Nút thao tác -->
							<div class="d-flex justify-content-between">
								<button type="button" class="btn btn-secondary px-4"
									onclick="history.back()">← Trở lại</button>
								<button type="submit" name="action" class="btn btn-primary px-4"
									value="update">Lưu lại</button>
							</div>

						</form>
					</div>
				</div>
			</div>
		</div>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
	<link rel="stylesheet"
		href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
	<script>
    ClassicEditor
        .create(document.querySelector('#editor'), {
            ckfinder: {
                uploadUrl: 'UploadImageServlet' // servlet upload ảnh
            }
        })
        .catch(error => {
            console.error(error);
        });
</script>

</body>
</html>
