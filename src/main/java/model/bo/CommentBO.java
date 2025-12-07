package model.bo;

import java.util.ArrayList;

import model.bean.CommentBean;
import model.dao.CommentDAO;

public class CommentBO {
	CommentDAO cm = new CommentDAO();
	
	public ArrayList<CommentBean> getCommentsByPostId(int postId) throws Exception {
		return cm.getCommentsByPostId(postId);
	}
	
	public int addComment(String content, int userId, int postId) throws Exception{
		return cm.addComment(content, userId, postId);
	}

}
