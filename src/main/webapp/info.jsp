<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Thông tin cá nhân</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
<style>
    body {
        background: linear-gradient(135deg, #ff9966, #ff5e62);
        min-height: 100vh;
        font-family: 'Segoe UI', sans-serif;
    }
    .profile-card {
        border-radius: 15px;
        box-shadow: 0 10px 25px rgba(0,0,0,0.2);
        background: #fff;
        padding: 30px;
    }
    .avatar-preview {
        width: 140px;
        height: 140px;
        object-fit: cover;
        border-radius: 50%;
        border: 3px solid #ff5e62;
    }
    .card-label {
        font-weight: 600;
        color: #495057;
    }
    .info-row {
        margin-bottom: 15px;
    }
</style>
<script>
    function enableEdit() {
        document.getElementById('info-display').style.display = 'none';
        document.getElementById('info-form').style.display = 'block';
    }
    function cancelEdit() {
        document.getElementById('info-form').style.display = 'none';
        document.getElementById('info-display').style.display = 'block';
    }
</script>
</head>
<body>
<c:import url="menu.jsp"></c:import>
<div class="container py-5">
    <div class="row justify-content-center">
        <div class="col-md-10 col-lg-8">
            <div class="profile-card">
                <div class="d-flex align-items-center mb-4">
                    <div class="me-4 text-center">
                        <c:choose>
                            <c:when test="${not empty user.avatar}">
                                <img src="${user.avatar}" alt="avatar" class="avatar-preview">
                            </c:when>
                            <c:otherwise>
                                <img src="https://th.bing.com/th/id/OIP.8BMDCz1aCiyD6rVRYuaw_QHaD4?w=287&h=180&c=7&r=0&o=7&cb=12&pid=1.7&rm=3" 
                                     alt="avatar" class="avatar-preview">
                            </c:otherwise>
                        </c:choose>
                    </div>
                    <div class="flex-grow-1">
                        <h3 class="mb-1">${user.fullname}</h3>
                        <span class="badge bg-primary">${user.role}</span>
                    </div>
                    <div>
                        <a href="TrangChuController" class="btn btn-outline-secondary">Quay lại</a>
                    </div>
                </div>

                <hr>

                <!-- Thông báo -->
                <c:if test="${not empty msg}">
                    <div class="alert alert-info">${msg}</div>
                </c:if>

                <!-- Chế độ đọc -->
                <div id="info-display">
                    <div class="info-row"><strong>Email:</strong> ${user.email}</div>
                    <div class="info-row"><strong>Ngày đăng ký:</strong> 
                        <fmt:formatDate value="${user.createdate}" pattern="dd/MM/yyyy HH:mm"/>
                    </div>
                    <button class="btn btn-success mt-3" onclick="enableEdit()">Chỉnh sửa</button>
                </div>

                <!-- Form chỉnh sửa -->
                <form id="info-form" action="KhachHangController" method="POST" enctype="multipart/form-data" style="display:none;">
                    <input type="hidden" name="id" value="${user.id}" />
                    
                    <div class="mb-3">
                        <label class="form-label card-label">Họ và tên</label>
                        <input name="fullname" type="text" class="form-control" value="${user.fullname}" required>
                    </div>
                    
                    <div class="mb-3">
                        <label class="form-label card-label">Email</label>
                        <input name="email" type="email" class="form-control" value="${user.email}" required>
                    </div>
                    
                    <div class="mb-3">
                        <label class="form-label card-label">Mật khẩu</label>
                        <input name="password" type="password" class="form-control" placeholder="Để trống nếu không đổi">
                    </div>

                    <div class="mb-3">
                        <label class="form-label card-label">Avatar</label>
                        <input name="avatarFile" class="form-control" type="file" accept="image/*">
                    </div>

                    <div class="d-flex justify-content-between">
                        <div>
                            <a href="${pageContext.request.contextPath}/ChangePassword" class="btn btn-outline-warning">Đổi mật khẩu</a>
                        </div>
                        <div>
                            <button type="submit" class="btn btn-primary" name="actionSubmit" value="update">Lưu thay đổi</button>
                            <button type="button" class="btn btn-secondary" onclick="cancelEdit()">Hủy</button>
                        </div>
                    </div>
                </form>

            </div>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
