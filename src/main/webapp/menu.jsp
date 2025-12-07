<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>


<nav class="navbar navbar-expand-lg bg-dark navbar-dark">
	<div class="container-fluid">
		<a class="navbar-brand" href="TrangChuController">HotNews</a>

		<button class="navbar-toggler" type="button" data-bs-toggle="collapse"
			data-bs-target="#navbarNav">
			<span class="navbar-toggler-icon"></span>
		</button>

		<div class="collapse navbar-collapse" id="navbarNav">
			<ul class="navbar-nav me-auto">
				<li class="nav-item"><a class="nav-link active"
					href="TrangChuController">Trang chủ</a></li>

				<c:forEach var="dm" items="${danhmuc }" varStatus="i">
					<c:if test="${i.index < 3 }">
						<li class="nav-item"><a class="nav-link"
							href="TrangChuController?loaidanhmuc=${dm.getSlug() }">${dm.getName() }</a></li>
					</c:if>
				</c:forEach>

			</ul>
			<select class="form-select w-auto me-3"
				onchange="window.location.href='TrangChuController?loaidanhmuc=' + this.value">
				<option selected disabled>Chọn danh mục</option>
				<c:forEach var="dm" items="${danhmuc }">
					<option value="${dm.getSlug() }" <c:if test="${dm.getSlug() eq param.loaidanhmuc }">Selected</c:if> >${dm.getName() }</option>
				</c:forEach>
			</select>

			<form class="d-flex align-items-center" method="get"
				action="TrangChuController">
				<input class="form-control me-2" type="search"
					placeholder="Tìm kiếm" name="search" value="${param.search }">
				<button class="btn btn-outline-light" name="action" type="submit"
					style="height: 38px; width: 140px;" value="search">Tìm
					kiếm</button>
			</form>


			<ul class="navbar-nav ms-auto">

				<li style="display: ${sessionScope.user == null ? 'block' : 'none'}"
					class="nav-item"><a class="nav-link" href="DangNhapController">
						<i class="bi bi-box-arrow-in-right"></i> Đăng nhập
				</a></li>

				<li class="nav-item dropdown"
					style="display: ${sessionScope.user == null ? 'none' : 'block'}">
					<a class="nav-link dropdown-toggle d-flex align-items-center"
					href="#" id="userMenu" role="button" data-bs-toggle="dropdown"
					aria-expanded="false">
						<c:choose>
							<c:when test="${not empty user.avatar}">
								<img style="width: 25px; height: 25px; border-radius: 50%;" src="${user.avatar}" alt="avatar" class="avatar-preview">
							</c:when>
							<c:otherwise>
								<img
						style="width: 25px; height: 25px; border-radius: 50%;" alt=""
						src="https://th.bing.com/th/id/OIP.8BMDCz1aCiyD6rVRYuaw_QHaD4?w=287&h=180&c=7&r=0&o=7&cb=12&pid=1.7&rm=3">
							</c:otherwise>
						</c:choose>
				</a>
					<ul class="dropdown-menu dropdown-menu-end shadow"
						aria-labelledby="userMenu">
						<li><a class="dropdown-item" href="info.jsp">Thông tin cá
								nhân</a></li>
						<li><a class="dropdown-item" href="BaiDaThich">Bài viết đã thích</a></li>
						<c:if test="${sessionScope.user.role == 'editor'}">
							<li><a class="dropdown-item" href="NewsController">Bài
									viết của tôi</a></li>
						</c:if>

						<li><hr class="dropdown-divider"></li>
						<li><a class="dropdown-item text-danger"
							href="DangXuatController">Đăng xuất</a></li>
					</ul>
				</li>

			</ul>

			</ul>
		</div>
	</div>
</nav>

<!---

<div class="position-absolute z-3 bg-white rounded-3 shadow"
     style="top: 50px; right: 20px; min-width: 200px;">
  <div class="list-group list-group-flush">
    <a href="#" class="list-group-item list-group-item-action text-dark fw-bolb">Thông tin cá nhân</a>
    <a href="#" class="list-group-item list-group-item-action text-dark fw-bolb">Bài viết đã thích</a>
    <a href="#" class="list-group-item list-group-item-action text-dark fw-bolb">Bài viết của tôi</a>
    <a href="#" class="list-group-item list-group-item-action text-danger fw-bolb">Đăng xuất</a>
  </div>
</div>

 --->
