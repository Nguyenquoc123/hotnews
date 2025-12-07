package model.bo;

import java.util.ArrayList;

import model.bean.PostBean;
import model.dao.PostDao;

public class PostBo {
	PostDao p = new PostDao();
	
	public ArrayList<PostBean> getAllPost() throws Exception{
		return p.getAllPost();
	}
	
	public int thembai( String title, String thumnail, String content, int userId, int categoryId) throws Exception{
		return p.thembai(title, thumnail, content, userId, categoryId);
	}
	
	public ArrayList<PostBean> getDS(int userId) throws Exception{
		return p.getDS(userId);
	}
	
	public ArrayList<PostBean> getDSByCategory(String slug, int userId) throws Exception{
		return p.getDSByCategory(slug, userId);
	}
	
	public ArrayList<PostBean> searchNews(String search, int userId) throws Exception{
		return p.searchNews(search, userId);
	}
	
	public ArrayList<PostBean> searchNewsByEditor(String search, int userId) throws Exception{
		return p.searchNewsByEditor(search, userId);
	}
	
	public ArrayList<PostBean> getDSByUser(int userId) throws Exception{
		return p.getDSByUser(userId);
	}
	
	public PostBean getBySlug(String slug, int userId) throws Exception {
		return p.getBySlug(slug, userId);
	}
	
	public PostBean getById(long post_id) throws Exception {
		return p.getById(post_id);
	}
	
	public int updatebai(int post_id, String title, String thumbnail, String content, int categoryId) throws Exception {
		return p.updatebai(post_id, title, thumbnail, content, categoryId);
	}
	
	public int deletebai(int post_id) throws Exception {
		return p.deletebai(post_id);
	}
	
	public ArrayList<PostBean> getDSDaLike(int userId) throws Exception{
		return p.getDSDaLike(userId);
	}
	
	public int duyetBai(int post_id) throws Exception {
		return p.duyetBai(post_id);
	}
	
	public ArrayList<PostBean> searchPosts(String keyword) throws Exception {
		return p.searchPosts(keyword);
	}
}
