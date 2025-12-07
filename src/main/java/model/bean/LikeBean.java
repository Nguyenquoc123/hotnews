package model.bean;

public class LikeBean {
	private int likeId;
	private int userId;
	private int targetId;
	private String targetType;
	public LikeBean(int likeId, int userId, int targetId, String targetType) {
		super();
		this.likeId = likeId;
		this.userId = userId;
		this.targetId = targetId;
		this.targetType = targetType;
	}
	public LikeBean() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getLikeId() {
		return likeId;
	}
	public void setLikeId(int likeId) {
		this.likeId = likeId;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public int getTargetId() {
		return targetId;
	}
	public void setTargetId(int targetId) {
		this.targetId = targetId;
	}
	public String getTargetType() {
		return targetType;
	}
	public void setTargetType(String targetType) {
		this.targetType = targetType;
	}
	
	
}
