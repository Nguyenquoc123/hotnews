package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.bean.User;
import model.bo.LikeBO;

/**
 * Servlet implementation class LikeController
 */
@WebServlet("/LikeController")
public class LikeController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LikeController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		
		LikeBO likeBo = (LikeBO) session.getAttribute("likeBO");
		if(likeBo == null) {
			likeBo = new LikeBO();
			session.setAttribute("likeBO", likeBo);
		}
		
		User user = (User) session.getAttribute("user");
		if(user == null) {
			response.sendRedirect("DangNhapController");
			return;
		}
		String action = request.getParameter("action");
		String postId = request.getParameter("postId");
		String type = request.getParameter("typeLike");
		System.out.println(action + postId + type);
		try {
			if("post".equals(type)) {
				System.out.println("Like post " + postId);
				likeBo.likePost(user.getId(), Integer.valueOf(postId));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		
		String referer = request.getHeader("referer");
	    if (referer != null) {
	    	System.out.println("Slug con gà==" + postId);
	        response.sendRedirect(referer);
	    } else {
	        response.sendRedirect("TrangChuController");
	    }
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
