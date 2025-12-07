package model.bo;

import java.util.ArrayList;

import model.bean.User;
import model.dao.UserDAO;

public class UserBO {
	UserDAO user = new UserDAO();
	
	public int updateUser(int userId, String fullname, String email, String password, String avatar) throws Exception {
		return user.updateUser(userId, fullname, email, password, avatar);
	}
	
	public User getUserById(int userId) throws Exception {
		return user.getUserById(userId);
	}

	public ArrayList<User> getAllUsers() throws Exception {
		return user.getAllUsers();
	}
	
	public int addUser(String fullName, String email, String password, String role, String avatar, int status) throws Exception {
		return user.addUser(fullName, email, password, role, avatar, status);
	}
	
	public int updateUserByAdmin(int userId, String fullName, String email, String password, String role, String avatar, int status) throws Exception {
		return user.updateUserByAdmin(userId, fullName, email, password, role, avatar, status);
	}
	
	public int deleteUser(int userId) throws Exception {
		return user.deleteUser(userId);
	}
	
	public int updateStatus(int userId, int status) throws Exception {
		return user.updateStatus(userId, status);
	}
	
	public ArrayList<User> searchUsers(String keyword, String status) throws Exception {
		return user.searchUsers(keyword, status);
	}
}
