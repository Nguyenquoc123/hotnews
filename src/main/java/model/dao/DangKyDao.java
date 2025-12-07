package model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;

import dungchung.DungChung;
import model.bean.User;

public class DangKyDao {
	Connection cn;

	public void KetNoi() throws Exception {
		// Nạp database driver

		Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		cn = DriverManager.getConnection(DungChung.url, DungChung.un, DungChung.pass);
	}

	public boolean dangky(String full_name, String email, String password) throws Exception {
		KetNoi();
		if (!checkEmail(email)) {
			return false;
		}

		String sql = "INSERT INTO users(full_name, email, password) VALUES (?, ?, ?)";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, full_name);
		cmd.setString(2, email);
		cmd.setString(3, password);

		int rows = cmd.executeUpdate();
		cmd.close();
		cn.close();

		// Nếu thêm thành công (>=1 dòng) → trả về true
		return rows > 0;

	}
	
	public User getUserbyEmail(String email) throws Exception{
		KetNoi();
		String sql = "select * from users where email = ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, email);
		ResultSet rs = cmd.executeQuery();
		User user = null;
		if(rs.next()) {
			int id = rs.getInt("user_id"); 
			String password = rs.getString("password");
			String fullname = rs.getString("full_name");
			String role = rs.getString("role");
			String avatar = rs.getString("avatar");
			Date createdate = rs.getDate("created_at");
			int status = rs.getInt("status");
			user = new User(id, password, email, fullname, role, avatar, createdate, status);
		}
		rs.close();
		cmd.close();
		cn.close();
		return user;
	}

	public boolean checkEmail(String email) throws Exception {
		String sql = "select * from Users where email = ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, email);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			return false;
		}
		return true;
	}
}
