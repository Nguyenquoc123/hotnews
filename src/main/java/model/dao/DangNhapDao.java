package model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import dungchung.DungChung;
import model.bean.User;



public class DangNhapDao {
	Connection cn;

	public void KetNoi() throws Exception {
		// Nạp database driver

		Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		cn = DriverManager.getConnection(DungChung.url, DungChung.un, DungChung.pass);
	}
	
	public User ktDangNhap(String email, String password) throws Exception {
		KetNoi();
		System.out.println("kết nối database");
		User user = null;
		String sql = "select * from users where email = ? and password = ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, email);
		cmd.setString(2, password);
		ResultSet rs = cmd.executeQuery();
		if(rs.next()) {
			user = new User(rs.getInt("user_id"), rs.getString("password"), rs.getString("email"), rs.getString("full_name"), rs.getString("role"), rs.getString("avatar"), rs.getDate("created_at"), rs.getInt("status"));
		}
		return user;
	}
}
