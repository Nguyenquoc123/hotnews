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

import model.bean.PostBean;
import model.bean.User;
import model.bo.CategoryBo;
import model.bo.PostBo;

@WebServlet("/NewsController")
@MultipartConfig
public class NewsController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");

		HttpSession session = request.getSession();

		PostBo postBo = getPostBo(session);
		CategoryBo categoryBo = getCategoryBo(session);
		User user = (User) session.getAttribute("user");
		if (user == null) {
			response.sendRedirect("DangNhapController");
			return;
		}

		String action = request.getParameter("action");
		String title = request.getParameter("tieude");
		String content = request.getParameter("noidung");
		String category = request.getParameter("danhmuc");
		String postId = request.getParameter("post_id");
		String oldThumbnail = request.getParameter("thumnailOld");

		Part thumbnail = request.getPart("thumbnail");

		String error = validateInput(title, content, category, action, postId);
		try {
			if (error != null) {
				request.setAttribute("error", error);
				request.setAttribute("danhmuc", categoryBo.getDs());
				boolean editor = isEditor(user);
				if ("add".equals(action)) {
					if (editor)
						request.getRequestDispatcher("thembai.jsp").forward(request, response);
					else
						request.getRequestDispatcher("thembaiadmin.jsp").forward(request, response);
				}

				else if ("update".equals(action)) {
					request.setAttribute("postUpdate", postBo.getById(Long.valueOf(postId)));

					if (editor)
						request.getRequestDispatcher("updatebai.jsp").forward(request, response);
					else
						request.getRequestDispatcher("updatebaibaoadmin.jsp").forward(request, response);
				}
				return;
			}

			String imageUrl = uploadImage(thumbnail, oldThumbnail, request);

			if ("add".equals(action)) {
				postBo.thembai(title, imageUrl, content, user.getId(), Integer.parseInt(category));
			} else if ("update".equals(action)) {
				postBo.updatebai(Integer.parseInt(postId), title, imageUrl, content, Integer.parseInt(category));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		doGet(request, response);
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");

		HttpSession session = request.getSession();
		User user = (User) session.getAttribute("user");
		if (user == null) {
			response.sendRedirect("DangNhapController");
			return;
		}

		CategoryBo categoryBo = getCategoryBo(session);
		PostBo postBo = getPostBo(session);

		String page = "";
		String add = request.getParameter("add");
		String update = request.getParameter("update");
		String delete = request.getParameter("delete");
		String keyword = request.getParameter("search");
		String postId = request.getParameter("post_id");

		try {
			request.setAttribute("danhmuc", categoryBo.getDs());
			if ("editor".equals(user.getRole())) {


				if (add != null)
					page = "thembai.jsp";
				else if (update != null)
				{
					request.setAttribute("postUpdate", postBo.getById(Long.valueOf(postId)));
					page = "updatebai.jsp";
				}
					
				else if (delete != null) {
					postBo.deletebai(Integer.parseInt(delete));
				}

				if (page.equals("")) {
					page = "hienthinews.jsp";
					if (keyword == null || keyword.isBlank())
						request.setAttribute("dsNews", postBo.getDSByUser(user.getId()));
					else {
						System.out.println("Tim kiems editor");
						request.setAttribute("dsNews", postBo.searchNewsByEditor("%" + keyword.trim() + "%", user.getId()));					
					}
	
				}

			} else if ("admin".equals(user.getRole())) {

				if (add != null)
					page = "thembaiadmin.jsp";
				else if (update != null) {
					request.setAttribute("postUpdate", postBo.getById(Long.valueOf(postId)));
					page = "updatebaibaoadmin.jsp";
				}
				else if (delete != null) {
					postBo.deletebai(Integer.parseInt(delete));
				}

				if (page.equals("")) {
					page = "qlbaibao.jsp";
					if (keyword == null || keyword.isBlank())
						request.setAttribute("dsNews", postBo.getAllPost());
					else
						request.setAttribute("dsNews", postBo.searchPosts("%" + keyword.trim() + "%"));
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		request.getRequestDispatcher(page).forward(request, response);
	}

	// ======================= Helper Methods =======================

	private String validateInput(String title, String content, String category, String action, String postId) {
		if (title == null || title.isBlank())
			return "Tiêu đề không được để trống!";
		if (content == null || content.isBlank())
			return "Nội dung không được để trống!";
		if (category == null || category.isBlank())
			return "Danh mục không hợp lệ!";

		if ("update".equals(action) && (postId == null || postId.isBlank()))
			return "Thiếu ID bài viết cần cập nhật!";

		return null; // OK
	}

	private User getUser(HttpSession session, HttpServletResponse response) throws IOException {
		User user = (User) session.getAttribute("user");
		if (user == null) {
			response.sendRedirect("dangnhap.jsp");
		}
		return user;
	}

	private PostBo getPostBo(HttpSession session) {
		PostBo postBo = (PostBo) session.getAttribute("postbo");
		if (postBo == null) {
			postBo = new PostBo();
			session.setAttribute("postbo", postBo);
		}
		return postBo;
	}

	private CategoryBo getCategoryBo(HttpSession session) {
		CategoryBo bo = (CategoryBo) session.getAttribute("danhmucbo");
		if (bo == null) {
			bo = new CategoryBo();
			session.setAttribute("danhmucbo", bo);
		}
		return bo;
	}

	private boolean isEmpty(String s) {
		return s == null || s.trim().isEmpty();
	}

	private boolean isEditor(User user) {
		return "editor".equals(user.getRole());
	}

	private void redirectForm(HttpServletRequest request, HttpServletResponse response, String action, User user,
			String postId) throws ServletException, IOException {
		boolean editor = isEditor(user);
		if ("add".equals(action)) {
			if (editor)
				request.getRequestDispatcher("thembai.jsp").forward(request, response);
			else
				request.getRequestDispatcher("thembaiadmin.jsp").forward(request, response);
		}

		else if ("update".equals(action)) {
			request.setAttribute("postUpdate", postId);
			if (editor)
				request.getRequestDispatcher("updatebai.jsp").forward(request, response);
			else
				request.getRequestDispatcher("updatebaibaoadmin.jsp").forward(request, response);
		}

	}

	private String uploadImage(Part thumbnail, String old, HttpServletRequest request) throws IOException {
		if (thumbnail == null || thumbnail.getSize() == 0) {
			return old; // keep old image
		}

		String uploadPath = request.getServletContext().getRealPath("/uploads");
		File uploadDir = new File(uploadPath);
		if (!uploadDir.exists())
			uploadDir.mkdirs();

		String fileName = Paths.get(thumbnail.getSubmittedFileName()).getFileName().toString();
		String filePath = uploadPath + File.separator + fileName;

		thumbnail.write(filePath);

		return "uploads/" + fileName;
	}

	private void forwardByRole(HttpServletRequest request, HttpServletResponse response, User user, String editorPage,
			String adminPage) throws ServletException, IOException {
		if (isEditor(user))
			request.getRequestDispatcher(editorPage).forward(request, response);
		else
			request.getRequestDispatcher(adminPage).forward(request, response);
	}
}
