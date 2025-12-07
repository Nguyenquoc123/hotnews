package model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import dungchung.DungChung;
import model.bean.User;

public class UserDAO {
	Connection cn;

	public void KetNoi() throws Exception {
		// Nạp database driver

		Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		cn = DriverManager.getConnection(DungChung.url, DungChung.un, DungChung.pass);
	}
	
	public int updateUser(int userId, String fullname, String email, String password, String avatar) throws Exception {
	    KetNoi();

	    // Câu lệnh UPDATE
	    String sql = "UPDATE users " +
	                 "SET full_name = ?, email = ?, password = ?, avatar = ? " +
	                 "WHERE user_id = ?";

	    PreparedStatement cmd = cn.prepareStatement(sql);
	    cmd.setString(1, fullname);
	    cmd.setString(2, email);
	    cmd.setString(3, password);
	    cmd.setString(4, avatar);
	    cmd.setInt(5, userId);

	    int kq = cmd.executeUpdate(); // Trả về 1 nếu cập nhật thành công

	    cmd.close();
	    cn.close();

	    return kq;
	}
	
	public User getUserById(int userId) throws Exception {
	    KetNoi();

	    String sql = "SELECT * FROM users WHERE user_id = ?";
	    PreparedStatement cmd = cn.prepareStatement(sql);
	    cmd.setInt(1, userId);

	    ResultSet rs = cmd.executeQuery();

	    User user = null;
	    if(rs.next()) {
			user = new User(rs.getInt("user_id"), rs.getString("password"), rs.getString("email"), rs.getString("full_name"), rs.getString("role"), rs.getString("avatar"), rs.getDate("created_at"), rs.getInt("status"));
		}

	    rs.close();
	    cmd.close();
	    cn.close();

	    return user; // trả về null nếu không tìm thấy
	}

	
	public ArrayList<User> getAllUsers() throws Exception {
	    KetNoi(); // Kết nối database

	    String sql = "SELECT * FROM users  where status <> 0";
	    PreparedStatement cmd = cn.prepareStatement(sql);
	    ResultSet rs = cmd.executeQuery();

	    ArrayList<User> users = new ArrayList<>();

	    while (rs.next()) {
	        User user = new User(
	            rs.getInt("user_id"),
	            rs.getString("password"),
	            rs.getString("email"),
	            rs.getString("full_name"),
	            rs.getString("role"),
	            rs.getString("avatar"),
	            rs.getDate("created_at"),
	            rs.getInt("status")
	        );
	        users.add(user);
	    }

	    rs.close();
	    cmd.close();
	    cn.close();

	    return users;
	}

	public int addUser(String fullName, String email, String password, String role, String avatar, int status) throws Exception {
	    KetNoi();

	    String sql = "INSERT INTO users (full_name, email, password, role, avatar, created_at, status) VALUES (?, ?, ?, ?, ?, GETDATE(), ?)";
	    PreparedStatement cmd = cn.prepareStatement(sql);

	    cmd.setString(1, fullName);
	    cmd.setString(2, email);
	    cmd.setString(3, password);
	    cmd.setString(4, role);
	    cmd.setString(5, avatar);
	    cmd.setInt(6, status);

	    int result = cmd.executeUpdate();

	    cmd.close();
	    cn.close();

	    return result;
	}


	public int updateUserByAdmin(int userId, String fullName, String email, String password, String role, String avatar, int status) throws Exception {
	    KetNoi();
	    System.out.println("Chạy update");
	    System.out.println(role + "  " + status);
	    String sql = "UPDATE users " +
	                 "SET full_name = ?, email = ?, password = ?, role = ?, avatar = ?, status = ? " +
	                 "WHERE user_id = ?";
	    
	    PreparedStatement cmd = cn.prepareStatement(sql);
	    cmd.setString(1, fullName);
	    cmd.setString(2, email);
	    cmd.setString(3, password);
	    cmd.setString(4, role);
	    cmd.setString(5, avatar);
	    cmd.setInt(6, status);
	    cmd.setInt(7, userId);

	    int result = cmd.executeUpdate();

	    cmd.close();
	    cn.close();

	    return result;
	}
	
	public int deleteUser(int userId) throws Exception {
	    KetNoi();

	    String sql = "UPDATE users SET status = 0 WHERE user_id = ?";
	    PreparedStatement cmd = cn.prepareStatement(sql);
	    cmd.setInt(1, userId);

	    int result = cmd.executeUpdate();

	    cmd.close();
	    cn.close();

	    return result;
	}
	
	public int updateStatus(int userId, int status) throws Exception {
	    KetNoi();
	    String sql = "UPDATE users SET status = ? WHERE user_id = ?";
	    PreparedStatement cmd = cn.prepareStatement(sql);
	    cmd.setInt(1, status);
	    cmd.setInt(2, userId);
	    int result = cmd.executeUpdate();
	    cmd.close();
	    cn.close();
	    return result;
	}

	public ArrayList<User> searchUsers(String keyword, String status) throws Exception {
	    KetNoi();

	    // Tạo câu SQL cơ bản
	    String sql = "SELECT * FROM users WHERE 1=1 AND status <> 0 ";

	    // Thêm điều kiện nếu có keyword
	    if (keyword != null && !keyword.trim().isEmpty()) {
	        sql += " AND (full_name LIKE ? OR email LIKE ?)";
	    }

	    // Thêm điều kiện nếu có status
	    if (status != null && !status.trim().isEmpty()) {
	        if (status.equals("active")) {
	            sql += " AND status = 1";
	        } else if (status.equals("block")) {
	            sql += " AND status = 2";
	        }
	    }

	    
	    PreparedStatement cmd = cn.prepareStatement(sql);

	    int index = 1;
	    if (keyword != null && !keyword.trim().isEmpty()) {
	        String kw = "%" + keyword.trim() + "%";
	        cmd.setString(index++, kw);
	        cmd.setString(index++, kw);
	    }
	    System.out.println(sql);
	    ResultSet rs = cmd.executeQuery();

	    ArrayList<User> list = new ArrayList<>();
	    while (rs.next()) {
	        User u = new User(
	            rs.getInt("user_id"),
	            rs.getString("password"),
	            rs.getString("email"),
	            rs.getString("full_name"),
	            rs.getString("role"),
	            rs.getString("avatar"),
	            rs.getDate("created_at"),
	            rs.getInt("status")
	        );
	        list.add(u);
	    }

	    rs.close();
	    cmd.close();
	    cn.close();

	    return list;
	}



}
