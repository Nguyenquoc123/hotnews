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
import model.bo.PostBo;

/**
 * Servlet implementation class TrangChuController
 */
@WebServlet("/TrangChuController")
public class TrangChuController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TrangChuController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		
		HttpSession session = request.getSession();
		CategoryBo ct = (CategoryBo) session.getAttribute("danhmucbo");
		if(ct == null) {
			ct = new CategoryBo();
		}
		
		PostBo p = (PostBo) session.getAttribute("postbo");
		if(p == null) {
			p = new PostBo();
			session.setAttribute("postbo", p);
		}
		
		User user = (User) session.getAttribute("user");
		int userId = user != null ? user.getId() : -1;
		
		String loaidanhmuc = request.getParameter("loaidanhmuc");
		String action = request.getParameter("action");
		String search = request.getParameter("search");
		
		try {
//			System.out.println("So bai" + p.getDS().size());
			request.setAttribute("danhmuc", ct.getDs());
			if(action != null && "search".equals(action)) {
				if(search == null)
					request.setAttribute("dsNews", p.getDS(userId));
				else {
					System.out.println("Tìm kiếm " + search);
					search = "%" + search + "%";
					request.setAttribute("dsNews", p.searchNews(search, userId));
				}
				
			}
			else if(loaidanhmuc != null) {
				request.setAttribute("dsNews", p.getDSByCategory(loaidanhmuc, userId));
			}
			else {
				request.setAttribute("dsNews", p.getDS(userId));
			}
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		request.getRequestDispatcher("index.jsp").forward(request, response);
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
