package model.bean;

import java.util.Date;

public class CommentBean {
	private int commentId;
	private int postId;
	private int userId;
	private String content;
	private String fullname;
	private String avatar;
	private Date createAt;
	
	public CommentBean() {
		// TODO Auto-generated constructor stub
	}

	public CommentBean(int commentId, int postId, int userId, String content, String fullname, String avatar, Date createAt) {
		super();
		this.commentId = commentId;
		this.postId = postId;
		this.userId = userId;
		this.content = content;
		this.fullname = fullname;
		this.avatar = avatar;				
		this.createAt = createAt;
	}

	
	public String getFullname() {
		return fullname;
	}

	public void setFullname(String fullname) {
		this.fullname = fullname;
	}

	public String getAvatar() {
		return avatar;
	}

	public void setAvatar(String avatar) {
		this.avatar = avatar;
	}

	public int getCommentId() {
		return commentId;
	}

	public void setCommentId(int commentId) {
		this.commentId = commentId;
	}

	public int getPostId() {
		return postId;
	}

	public void setPostId(int postId) {
		this.postId = postId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public Date getCreateAt() {
		return createAt;
	}

	public void setCreateAt(Date createAt) {
		this.createAt = createAt;
	}

}
