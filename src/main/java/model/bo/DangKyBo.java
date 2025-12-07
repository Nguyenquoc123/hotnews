package model.bo;

import model.bean.User;
import model.dao.DangKyDao;

public class DangKyBo {
	DangKyDao dk = new DangKyDao();
	
	public boolean dangky(String full_name, String email, String password) throws Exception {
		return dk.dangky(full_name, email, password);
	}
	
	public User getUserbyEmail(String email) throws Exception{
		return dk.getUserbyEmail(email);
	}
}
