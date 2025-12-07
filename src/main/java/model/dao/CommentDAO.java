package model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;

import dungchung.DungChung;
import model.bean.CommentBean;

public class CommentDAO {

	Connection cn;

	public void KetNoi() throws Exception {
		// Nạp database driver

		Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		cn = DriverManager.getConnection(DungChung.url, DungChung.un, DungChung.pass);
	}
	
	public ArrayList<CommentBean> getCommentsByPostId(int postId) throws Exception {
	    ArrayList<CommentBean> list = new ArrayList<>();
	    KetNoi();

	    String sql = """
	    	SELECT c.comment_id, c.content, c.created_at, u.full_name, u.user_id,  u.avatar 
	    		FROM comments c JOIN users u ON c.user_id = u.user_id 
	    		WHERE c.post_id = ? ORDER BY c.created_at DESC
	    		""";

	    PreparedStatement cmd = cn.prepareStatement(sql);
	    cmd.setInt(1, postId);
	    ResultSet rs = cmd.executeQuery();

	    while (rs.next()) {
	    	int commentId = rs.getInt("comment_id");
	    	int userId = rs.getInt("user_id");
	    	String content = rs.getString("content");
	    	Date createAt = rs.getDate("created_at");
	    	String fullname = rs.getString("full_name");
	    	String avatar = rs.getString("avatar");
	        CommentBean cm = new CommentBean(commentId, postId, userId, content, fullname, avatar, createAt);
	        list.add(cm);
	    }
	    rs.close();
	    cn.close();
	    return list;
	}
	
	public int addComment(String content, int userId, int postId) throws Exception{
		KetNoi();
		String sql = """
				insert into comments(content, user_id, post_id)
				values(?, ?, ?)
				""";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, content);
		cmd.setInt(2, userId);
		cmd.setInt(3, postId);
		int kq = cmd.executeUpdate();
		cmd.close();
		cn.close();
		return kq;
	}


}
