<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!-- Nếu có thông báo -->
<c:if test="${not empty msg}">
    <div id="popupThongBao" 
         class="alert alert-success text-center position-fixed top-0 start-50 translate-middle-x mt-3 shadow"
         style="z-index: 2000; width: 350px; opacity: 0; transition: opacity 0.5s ease;">
        ${msg}
    </div>

    <script>
        document.addEventListener("DOMContentLoaded", function () {
            const popup = document.getElementById("popupThongBao");

            // Hiện popup (fade in)
            setTimeout(() => {
                popup.style.opacity = "1";
                Console.log('Ko co chạy');
            }, 100);

            // 3 giây sau thì ẩn dần (fade out)
            setTimeout(() => {
                popup.style.opacity = "0";
            }, 3000);

            // Ẩn hoàn toàn sau 3.5 giây
            setTimeout(() => {
                popup.style.display = "none";
            }, 3500);
        });
    </script>
</c:if>
