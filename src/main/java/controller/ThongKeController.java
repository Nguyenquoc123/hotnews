package controller;

import java.io.IOException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.websocket.Session;

import model.bo.ThongKeBO;

/**
 * Servlet implementation class ThongKeController
 */
@WebServlet("/ThongKeController")
public class ThongKeController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ThongKeController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession();
		
		ThongKeBO tkbo = (ThongKeBO) session.getAttribute("tkbo");
		if(tkbo == null) {
			tkbo = new ThongKeBO();
			session.setAttribute("tkbo", tkbo);
		}
		
		String loaiThongKe = request.getParameter("loaiThongKe");
		String namBatDau = request.getParameter("namBatDau");
		String namKetThuc = request.getParameter("namKetThuc");
		String namThang = request.getParameter("namThang");
		String ngayBatDau = request.getParameter("ngayBatDau");
		String ngayKetThuc = request.getParameter("ngayKetThuc");
		
		System.out.println("loai thong ke" + loaiThongKe);
		
		String row = "";
		Map<String, Integer> dashboard = null;
		List<Map<String, Object>> tkBaiTheoThoiGian = null;
		List<Map<String, Object>> tkTaiKhoanTheoThoiGian = null;
		List<Map<String, Object>> tkBaiTheoDanhMuc = null;
		List<Map<String, Object>> tkBaiTheoUser = null;
		try {
			dashboard = tkbo.getDashBoard();
			
			request.setAttribute("tongTaiKhoan", dashboard.get("TongUser"));
			request.setAttribute("soTaiKhoanKhoa", dashboard.get("BiKhoa"));
			request.setAttribute("soTaiKhoanHoatDong", dashboard.get("HoatDong"));

			request.setAttribute("tongBaiViet", dashboard.get("TongPost"));
			request.setAttribute("soChoDuyet", dashboard.get("DangChoDuyet"));
			request.setAttribute("soDaDuyet", dashboard.get("DaDuyet"));
			
			if(loaiThongKe != null && loaiThongKe != "") {
				if("nam".equals(loaiThongKe)) {
					row = "Năm";
					tkBaiTheoThoiGian = tkbo.thongKeBaiTheoNam(Integer.valueOf(namBatDau), Integer.valueOf(namKetThuc));
					tkTaiKhoanTheoThoiGian = tkbo.thongKeUserTheoNam(Integer.valueOf(namBatDau), Integer.valueOf(namKetThuc));
					tkBaiTheoDanhMuc = tkbo.thongKeDanhMucTheoNam(Integer.valueOf(namBatDau), Integer.valueOf(namKetThuc));
					tkBaiTheoUser = tkbo.thongKeSoBaiUserTheoNam(Integer.valueOf(namBatDau), Integer.valueOf(namKetThuc));
				}
				else if("thang".equals(loaiThongKe)) {
					row = "Tháng";
					tkBaiTheoThoiGian = tkbo.getThongKeBaiVietTheoThang(Integer.valueOf(namThang));
					tkTaiKhoanTheoThoiGian = tkbo.getThongKeUserTheoThang(Integer.valueOf(namThang));
					tkBaiTheoDanhMuc = tkbo.getThongKeDanhMucTheoThang(Integer.valueOf(namThang));
					tkBaiTheoUser = tkbo.getThongKeBaiVietUserTheoThang(Integer.valueOf(namThang));
				}
				else if("ngay".equals(loaiThongKe)) {
					row = "Ngày";
					tkBaiTheoThoiGian = tkbo.getThongKeBaiVietTheoNgay(Date.valueOf(ngayBatDau), Date.valueOf(ngayKetThuc));
					tkTaiKhoanTheoThoiGian = tkbo.getThongKeUserTheoNgay(Date.valueOf(ngayBatDau), Date.valueOf(ngayKetThuc));
					tkBaiTheoDanhMuc = tkbo.getThongKeDanhMucTheoNgay(Date.valueOf(ngayBatDau), Date.valueOf(ngayKetThuc));
					tkBaiTheoUser = tkbo.getThongKeBaiVietUserTheoNgay(Date.valueOf(ngayBatDau), Date.valueOf(ngayKetThuc));
				}
				request.setAttribute("row", row);
				request.setAttribute("tkBaiTheoThoiGian", tkBaiTheoThoiGian);
				request.setAttribute("tkTaiKhoanTheoThoiGian", tkTaiKhoanTheoThoiGian);
				request.setAttribute("tkBaiTheoDanhMuc", tkBaiTheoDanhMuc);
				request.setAttribute("tkBaiTheoUser", tkBaiTheoUser);
				
			}
			else {
				java.util.Date now = new java.util.Date();
				System.out.println(now.getYear());
				request.setAttribute("row", "Tháng");
				tkBaiTheoThoiGian = tkbo.getThongKeBaiVietTheoThang(1900 + now.getYear());
				tkTaiKhoanTheoThoiGian = tkbo.getThongKeUserTheoThang(1900 + now.getYear());
				tkBaiTheoDanhMuc = tkbo.getThongKeDanhMucTheoThang(1900 + now.getYear());
				tkBaiTheoUser = tkbo.getThongKeBaiVietUserTheoThang((1900 + now.getYear()));
				request.setAttribute("tkBaiTheoThoiGian", tkBaiTheoThoiGian);
				request.setAttribute("tkTaiKhoanTheoThoiGian", tkTaiKhoanTheoThoiGian);
				request.setAttribute("tkBaiTheoDanhMuc", tkBaiTheoDanhMuc);
				request.setAttribute("tkBaiTheoUser", tkBaiTheoUser);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	

		request.getRequestDispatcher("dashboard.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
