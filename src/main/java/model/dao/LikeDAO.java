package model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import dungchung.DungChung;

public class LikeDAO {
	Connection cn;

	public void KetNoi() throws Exception {
		// Nạp database driver

		Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		cn = DriverManager.getConnection(DungChung.url, DungChung.un, DungChung.pass);
	}
	
	public int likePost(int userId, int postId) throws Exception{
		String sql = "insert into likes(user_id, target_id, target_type)\r\n"
				+ "values(?, ?, 'post')";
		if(checkLike(userId, postId))
		{
			sql = "delete from likes where user_id = ? and target_id = ? and target_type = 'post'";
		}
		KetNoi();
		
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setInt(1, userId);
		cmd.setInt(2, postId);
		int kq = cmd.executeUpdate();
		
		cmd.close();
		cn.close();
		return kq;
	}
	
	public boolean checkLike(int userId, int postId) throws Exception{
		KetNoi();
		String sql = "select * from likes \r\n"
				+ "where target_id = ? and user_id = ? and target_type = 'post'";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setInt(1, postId);
		cmd.setInt(2, userId);
		ResultSet rs = cmd.executeQuery();
		if(rs.next())
			return true;
		return false;
	}
}
