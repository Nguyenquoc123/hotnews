package model.bo;

import model.dao.LikeDAO;

public class LikeBO {
	LikeDAO like = new LikeDAO();
	
	public int likePost(int userId, int postId) throws Exception{
		return like.likePost(userId, postId);
	}

}
