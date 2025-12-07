package model.bo;

import model.bean.User;
import model.dao.DangNhapDao;

public class DangNhapBo {
	DangNhapDao dn = new DangNhapDao();
	
	public User ktDangNhap(String email, String password) throws Exception {
		return dn.ktDangNhap(email, password);
	}
}
