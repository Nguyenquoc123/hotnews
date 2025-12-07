package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.bean.User;
import model.bo.CategoryBo;
import model.bo.CommentBO;
import model.bo.PostBo;

/**
 * Servlet implementation class XemChiTietNewsController
 */
@WebServlet("/XemChiTietNewsController")

public class XemChiTietNewsController extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");

		HttpSession session = request.getSession();

		User user = (User) session.getAttribute("user");
		int userId = user != null ? user.getId() : -1;

		CategoryBo ct = (CategoryBo) session.getAttribute("danhmucbo");
		if (ct == null) {
			ct = new CategoryBo();
			session.setAttribute("danhmucbo", ct);
		}
		String slug = request.getParameter("slug");
		String postId = request.getParameter("postId");
		System.out.println("POst id" + postId);
		String content = request.getParameter("content");
		String action = request.getParameter("action");
		System.out.println("Slug chi tiết bài viết: " + slug);

		PostBo postBo = (PostBo) session.getAttribute("postbo");
		if (postBo == null) {
			postBo = new PostBo();
			session.setAttribute("postbo", postBo);
		}

		CommentBO cmbo = (CommentBO) session.getAttribute("commentbo");
		if (cmbo == null) {
			cmbo = new CommentBO();
			session.setAttribute("commentbo", cmbo);
		}
		try {
			if (action != null && "addComment".equals(action)) {
				System.out.println("Chạy nè");
				if (user == null) {
					response.sendRedirect("DangNhapController");
					return;
				}

				System.out.println("Chạy nè");
				cmbo.addComment(content, user.getId(), Integer.valueOf(postId));
				response.sendRedirect("XemChiTietNewsController?slug=" + slug + "&postId=" + postId);
				return;
			}

			request.setAttribute("danhmuc", ct.getDs());
			request.setAttribute("news", postBo.getBySlug(slug, userId));
			request.setAttribute("dscomment", cmbo.getCommentsByPostId(Integer.valueOf(postId)));
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (user != null && user.getRole().equals("admin")) {
			request.getRequestDispatcher("xemchitietAdmin.jsp").forward(request, response);
			return;
		}
		request.getRequestDispatcher("chitiet.jsp").forward(request, response);

	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
	    doGet(request, response);
	}

}
