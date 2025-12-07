package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.bean.Category;
import model.bo.CategoryBo;

/**
 * Servlet implementation class CategoryController
 */
@WebServlet("/CategoryController")
public class CategoryController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public CategoryController() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		HttpSession session = request.getSession();
		CategoryBo ct = (CategoryBo) session.getAttribute("danhmucbo");
		if (ct == null) {
			ct = new CategoryBo();
		}

		String action = request.getParameter("action");
		String name = request.getParameter("tenDanhMuc");
		String slug = request.getParameter("slug");
		String id = request.getParameter("id");
		String keyword = request.getParameter("keyword");
		if (action != null) {
			if (action.equals("add")) {
				if (name == null || slug == null) {
					request.getRequestDispatcher("themdanhmuc.jsp").forward(request, response);
					return;
				}
				Category c = new Category();
				c.setName(name);
				c.setSlug(slug);
				try {
					boolean kq = ct.themCategory(c);
					if (!kq) {
						request.getRequestDispatcher("themdanhmuc.jsp").forward(request, response);
						return;
					}
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			else if(action.equals("update")) {
				try {
					Category dm;
					if(id != null && name != null && slug != null) {
						dm = new Category(Integer.valueOf(id), name, slug);
						ct.suaCategory(dm);
					}
					else {
						dm = ct.timDanhMuc(Integer.valueOf(id));
						request.setAttribute("id", dm.getId());
						request.setAttribute("tenDanhMuc", dm.getName());
						request.setAttribute("slug", dm.getSlug());
						request.getRequestDispatcher("suadanhmuc.jsp").forward(request, response);
						return;
					}
					
					
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			else if(action.equals("delete")) {
				try {
					ct.xoaCategory(Integer.valueOf(id));
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		try {
			if(keyword != null && keyword != "")
				request.setAttribute("danhmuc", ct.timKiemDanhMuc(keyword));
			else
				request.setAttribute("danhmuc", ct.getDs());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		session.setAttribute("danhmucbo", ct);
		request.getRequestDispatcher("danhmuc.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
