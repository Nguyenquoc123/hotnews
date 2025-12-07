package controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

import model.bean.User;
import model.bo.UserBO;

/**
 * Servlet implementation class KhachHangController
 */
@WebServlet("/KhachHangController")
@MultipartConfig
public class KhachHangController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public KhachHangController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		UserBO userbo = (UserBO) session.getAttribute("userBO");
		if(userbo == null) {
			userbo = new UserBO();
			session.setAttribute("userBO", userbo);
		}
		User user = (User) session.getAttribute("user");
		if(user == null) {
			response.sendRedirect("DangNhapController");
			return;
		}
		
		String action = request.getParameter("action");
		String userId = request.getParameter("id");
		String delete = request.getParameter("delete");
		String keyword = request.getParameter("keyword");
	    String status = request.getParameter("status");
		try {
			if(user.getRole().equals("admin")) {
				if(action != null)
				{
					if("editUser".equals(action)) {
						System.out.println("Update user");
						request.setAttribute("u", userbo.getUserById(Integer.valueOf(userId)));
						request.getRequestDispatcher("updateuserbyadmin.jsp").forward(request, response);
						return;
					}
					else if("addUser".equals(action)) {
						request.getRequestDispatcher("themuser.jsp").forward(request, response);
						return;
					}
					else if("viewinfo".equals(action)) {
						request.setAttribute("u", userbo.getUserById(Integer.valueOf(userId)));
						request.getRequestDispatcher("xeminfobyadmin.jsp").forward(request, response);
						return;
					}
					else if("lock".equals(action)) {
						userbo.updateStatus(Integer.valueOf(userId), 2);
					}
					else if("unlock".equals(action)) {
						userbo.updateStatus(Integer.valueOf(userId), 1);
					}
					
				}
				else if(delete != null) {
					System.out.println("Xóa user có id "+ delete);
					userbo.deleteUser(Integer.valueOf(delete));
				}
				
				System.out.println(keyword == null);
				System.out.println(status);
				if(keyword != null && status != null)
					request.setAttribute("dsUser", userbo.searchUsers(keyword, status));
				else
					request.setAttribute("dsUser", userbo.getAllUsers());
			}
			else {
				User u = userbo.getUserById(user.getId());
				session.setAttribute("user", u);
			}
			
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		if("admin".equals(user.getRole())) {
			request.getRequestDispatcher("qlusers.jsp").forward(request, response);
			return;
		}
		
		request.getRequestDispatcher("info.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		HttpSession session = request.getSession();
		
		UserBO userbo = (UserBO) session.getAttribute("userBO");
		if(userbo == null) {
			userbo = new UserBO();
			session.setAttribute("userBO", userbo);
		}
		
		User user = (User) session.getAttribute("user");
		if(user == null) {
			response.sendRedirect("DangNhapController");
			return;
		}
		
		String action = request.getParameter("actionSubmit");
		String fullname = request.getParameter("fullname");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		Part avatar = request.getPart("avatarFile");
		String role = request.getParameter("role");
		String status = request.getParameter("status");
	    
	    String img = request.getParameter("img");
	    String id = request.getParameter("id");
		System.out.println("action " + action);
		System.out.println("fullnam " + fullname);
		System.out.println("email " + email);
		System.out.println("pass " + password);
		
		String imageUrl = "";
		
		
		try {
			if(avatar != null && avatar.getSize() > 0) {
				System.out.println("err 2");
				// --- Lưu ảnh ---
				String uploadPath = getServletContext().getRealPath("/uploads");
				File uploadDir = new File(uploadPath);
				if (!uploadDir.exists())
					uploadDir.mkdirs();

				String fileName = Paths.get(avatar.getSubmittedFileName()).getFileName().toString();
				String filePath = uploadPath + File.separator + fileName;
				avatar.write(filePath);

				imageUrl = "uploads/" + fileName;
			}
			
			System.out.println("Dường dân ảnh" + imageUrl);
			System.out.println("Dường dân ảnh" + action);
			if(user.getRole().equals("admin")) {
				if(action.equals("addUser"))
					userbo.addUser(fullname, email, password, role, imageUrl, Integer.valueOf(status));
				else if("updateUser".equals(action)) {
					System.out.println("Id "+ id);
					System.out.println(imageUrl == "");
					System.out.println("Img " + img);
					System.out.println("Role " + role);
					System.out.println("Status " + status);
					if(imageUrl == "")
						imageUrl = img;
					userbo.updateUserByAdmin(Integer.valueOf(id), fullname, email, password, role, imageUrl, Integer.valueOf(status));
				}
			}
			else if("update".equals(action)) {
				System.out.println("Update thông tin cá nhận " + user.getId());
				userbo.updateUser(user.getId(), fullname, email, password, imageUrl);
			}
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		doGet(request, response);
	}

}
