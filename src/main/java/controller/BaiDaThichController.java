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
 * Servlet implementation class BaiDaThich
 */
@WebServlet("/BaiDaThich")
public class BaiDaThichController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public BaiDaThichController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		PostBo p = (PostBo) session.getAttribute("postbo");
		if (p == null) {
			p = new PostBo();
			session.setAttribute("postbo", p);
		}
		
		CategoryBo ct = (CategoryBo) session.getAttribute("danhmucbo");
		if(ct == null) {
			ct = new CategoryBo();
		}
		
		User user = (User) session.getAttribute("user");
		if(user == null) {
			response.sendRedirect("DangNhapController");
			return;
		}
		
		try {
			request.setAttribute("danhmuc", ct.getDs());
			request.setAttribute("dsNews", p.getDSDaLike(user.getId()));
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		request.getRequestDispatcher("baidathich.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
