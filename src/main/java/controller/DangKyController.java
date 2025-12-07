package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.websocket.Session;

import model.bean.User;
import model.bo.DangKyBo;

/**
 * Servlet implementation class DangKyController
 */
@WebServlet("/DangKyController")
public class DangKyController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DangKyController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String full_name = request.getParameter("full_name");
		
		if(email == null || password == null || full_name == null) {
			request.getRequestDispatcher("dangky.jsp").forward(request, response);
		}
		
		HttpSession session = request.getSession();
		
		DangKyBo dk = (DangKyBo) session.getAttribute("dangkybo");
		if(dk == null) {
			dk = new DangKyBo();
			session.setAttribute("dangkybo", dk);
		}
		try {
			boolean kq = dk.dangky(full_name, email, password);
			if(kq) {
				System.out.println("Dang ky thanh cong");
				User user = dk.getUserbyEmail(email);
				session.setAttribute("user", user);
				response.sendRedirect("TrangChuController");
			}
			else {
				System.out.println("Email da ton tai");
				request.getRequestDispatcher("dangky.jsp").forward(request, response);
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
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
