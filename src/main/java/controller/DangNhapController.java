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
import model.bo.DangNhapBo;

/**
 * Servlet implementation class DangNhapController
 */
@WebServlet("/DangNhapController")
public class DangNhapController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DangNhapController() {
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
		System.out.println("chạy ko");
		if(email == null || password == null) {
			System.out.println("chạy ko");
			request.getRequestDispatcher("dangnhap.jsp").forward(request, response);
			return;
		}
		
//		boolean err = false;
//		if (email.trim().isEmpty()) {
//			err = true;
//		    request.setAttribute("msgemail", "Email không được để trống!");
//		} else if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
//			err = true;
//		    request.setAttribute("msgemail", "Email không hợp lệ!");
//		}
//		
//		if(password.trim().isEmpty()) {
//			err = true;
//			request.setAttribute("msgpassword", "Vui lòng nhập mật khẩu!");
//		}
//		if(err) {
//			request.getRequestDispatcher("dangnhap.jsp").forward(request, response);
//			return;
//		}
		HttpSession session = request.getSession();
		DangNhapBo dn = (DangNhapBo) session.getAttribute("dangnhapbo");
		if(dn == null) {
			dn = new DangNhapBo();
			session.setAttribute("dangnhapno", dn);
		}
		try {
			User user = dn.ktDangNhap(email, password);
			session.setAttribute("user", user);
			if(user == null) {
				System.out.println("Fail login");
				request.setAttribute("msg", "Tài khoản hoặc mật khẩu không đúng!");
				request.getRequestDispatcher("dangnhap.jsp").forward(request, response);
				return;
			}
			else if(user.getRole().equals("admin")) {
				System.out.println("admin login");
				response.sendRedirect("CategoryController");
			}
			else if(user.getRole().equals("editor")) {
				System.out.println("nha bao login");
				response.sendRedirect("TrangChuController");
			}
			else if(user.getRole().equals("user")) {
				System.out.println("user login");
//				request.getRequestDispatcher("TrangChu").forward(request, response);
				response.sendRedirect("TrangChuController");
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
