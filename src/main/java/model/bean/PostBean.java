package model.bean;

import java.util.Date;

public class PostBean {
	private int postId;
	private String title;
	private String slug;
	private String thumnail;
	private String content;
	private String fullname;
	private String namecategory;
	private int categoryId;
	private String status;
	private Date createat;
	private boolean like;
	public PostBean() {
		super();
		// TODO Auto-generated constructor stub
	}
	public PostBean(int postId, String title, String slug, String thumnail, String content, String fullname, String namecategory,
			String status, Date createat, int categoryId, boolean like) {
		super();
		this.postId = postId;
		this.title = title;
		this.slug = slug;
		this.thumnail = thumnail;
		this.content = content;
		this.fullname = fullname;
		this.namecategory = namecategory;
		this.status = status;
		this.createat = createat;
		this.categoryId = categoryId;
		this.like = like;
	}
	
	
	
	public PostBean(int postId, String title, String slug, String thumnail, String content, String fullname,
			String namecategory, int categoryId, String status, Date createat) {
		super();
		this.postId = postId;
		this.title = title;
		this.slug = slug;
		this.thumnail = thumnail;
		this.content = content;
		this.fullname = fullname;
		this.namecategory = namecategory;
		this.categoryId = categoryId;
		this.status = status;
		this.createat = createat;
	}
	public boolean isLike() {
		return like;
	}
	public void setLike(boolean like) {
		this.like = like;
	}
	public int getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}
	public String getSlug() {
		return slug;
	}
	public void setSlug(String slug) {
		this.slug = slug;
	}
	public int getPostId() {
		return postId;
	}
	public void setPostId(int postId) {
		this.postId = postId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getThumnail() {
		return thumnail;
	}
	public void setThumnail(String thumnail) {
		this.thumnail = thumnail;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public String getFullname() {
		return fullname;
	}
	public void setFullname(String fullname) {
		this.fullname = fullname;
	}
	public String getNamecategory() {
		return namecategory;
	}
	public void setNamecategory(String namecategory) {
		this.namecategory = namecategory;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Date getCreateat() {
		return createat;
	}
	public void setCreateat(Date createat) {
		this.createat = createat;
	}
	
	
	
	
	
}
