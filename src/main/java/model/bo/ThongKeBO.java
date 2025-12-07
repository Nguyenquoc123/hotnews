package model.bo;

import java.util.ArrayList;
import java.util.Map;

import model.dao.ThongKeDAO;

public class ThongKeBO {
	ThongKeDAO tk = new ThongKeDAO();
	
	public Map<String, Integer> getDashBoard() throws Exception{
		return tk.getDashBoard();
	}
	
	public ArrayList<Map<String, Object>> thongKeBaiTheoNam(int startYear, int endYear) throws Exception {
		return tk.thongKeBaiTheoNam(startYear, endYear);
	}
	
	public ArrayList<Map<String, Object>> getThongKeBaiVietTheoThang(int year) throws Exception {
		return tk.getThongKeBaiVietTheoThang(year);
	}
	
	public ArrayList<Map<String, Object>> getThongKeBaiVietTheoNgay(java.sql.Date startDate, java.sql.Date endDate) throws Exception {
		return tk.getThongKeBaiVietTheoNgay(startDate, endDate);
	}
	
	public ArrayList<Map<String, Object>> thongKeUserTheoNam(int startYear, int endYear) throws Exception {
		return tk.thongKeUserTheoNam(startYear, endYear);
	}
	
	public ArrayList<Map<String, Object>> getThongKeUserTheoThang(int year) throws Exception {
		return tk.getThongKeUserTheoThang(year);
	}
	
	public ArrayList<Map<String, Object>> getThongKeUserTheoNgay(java.sql.Date startDate, java.sql.Date endDate) throws Exception {
		return tk.getThongKeUserTheoNgay(startDate, endDate);
	}
	
	public ArrayList<Map<String, Object>> thongKeDanhMucTheoNam(int startYear, int endYear) throws Exception {
		return tk.thongKeDanhMucTheoNam(startYear, endYear);
	}
	
	public ArrayList<Map<String, Object>> getThongKeDanhMucTheoThang(int year) throws Exception {
		return tk.getThongKeDanhMucTheoThang(year);
	}
	
	public ArrayList<Map<String, Object>> getThongKeDanhMucTheoNgay(java.sql.Date startDate, java.sql.Date endDate) throws Exception {
		return tk.getThongKeDanhMucTheoNgay(startDate, endDate);
	}
	
	public ArrayList<Map<String, Object>> thongKeSoBaiUserTheoNam(int startYear, int endYear) throws Exception {
		return tk.thongKeSoBaiUserTheoNam(startYear, endYear);
	}
	
	public ArrayList<Map<String, Object>> getThongKeBaiVietUserTheoThang(int year) throws Exception {
		return tk.getThongKeBaiVietUserTheoThang(year);
	}
	
	public ArrayList<Map<String, Object>> getThongKeBaiVietUserTheoNgay(java.sql.Date startDate, java.sql.Date endDate) throws Exception {
		return tk.getThongKeBaiVietUserTheoNgay(startDate, endDate);
	}
}
