package controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
@WebServlet("/UploadImageServlet")
@MultipartConfig
public class UploadImageServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {


        System.out.println("=== UploadImageServlet called ===");

        Part filePart = request.getPart("upload");
        if (filePart == null) {
            System.out.println("⚠️ Không nhận được file nào!");
            return;
        }

//        String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
//
//        // 🔹 1. Lưu file vào thư mục tạm (Tomcat)
//        String tempPath = getServletContext().getRealPath("/uploads");
//        File tempDir = new File(tempPath);
//        if (!tempDir.exists()) tempDir.mkdirs();
//
//        File tempFile = new File(tempDir, fileName);
//        filePart.write(tempFile.getAbsolutePath());
//        System.out.println("📁 File saved to temp: " + tempFile.getAbsolutePath());
//
//        // 🔹 2. Sao chép sang thư mục cố định trong project
//        // ⚠️ Đường dẫn này nên là đường dẫn thật đến thư mục webapp của bạn
//        // VD: C:/learnjava/HotNews/src/main/webapp/uploads
//        String permanentPath = "C:/learnjava/HotNews/src/main/webapp/uploads";
//        File permanentDir = new File(permanentPath);
//        if (!permanentDir.exists()) permanentDir.mkdirs();
//
//        File permanentFile = new File(permanentDir, fileName);
//        Files.copy(tempFile.toPath(), permanentFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
//        System.out.println("✅ Copied to project folder: " + permanentFile.getAbsolutePath());

        
        String uploadPath = getServletContext().getRealPath("/uploads");
		File uploadDir = new File(uploadPath);
		if (!uploadDir.exists())
			uploadDir.mkdirs();

		String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
		String filePath = uploadPath + File.separator + fileName;
		filePart.write(filePath);
        // 🔹 3. Trả về đường dẫn ảnh cho CKEditor (dùng /uploads/)
        String imageUrl = "uploads/" + fileName;

        // 🔹 4. Gửi phản hồi JSON đúng chuẩn CKEditor 5
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String jsonResponse = "{"
                + "\"uploaded\": true,"
                + "\"url\": \"" + imageUrl + "\""
                + "}";
        response.getWriter().write(jsonResponse);

        System.out.println("🌐 Image URL returned: " + imageUrl);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}

