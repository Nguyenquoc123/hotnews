package model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Date;

import dungchung.DungChung;
import model.bean.PostBean;

public class PostDao {
	Connection cn;

	public void KetNoi() throws Exception {
		// Nạp database driver

		Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		cn = DriverManager.getConnection(DungChung.url, DungChung.un, DungChung.pass);
	}
	
	public ArrayList<PostBean> getAllPost() throws Exception{
		KetNoi();
		String sql = "SELECT \r\n"
				+ "    p.*, \r\n"
				+ "    u.full_name, \r\n"
				+ "    c.name "
				+ "FROM posts p\r\n"
				+ "JOIN users u ON p.user_id = u.user_id\r\n"
				+ "JOIN categories c ON c.category_id = p.category_id;";
		PreparedStatement cmd = cn.prepareStatement(sql);
		
		ResultSet rs = cmd.executeQuery();
		ArrayList<PostBean> ds = new ArrayList<>();
		while(rs.next()) {
			int postId = rs.getInt("post_id");
			String title = rs.getString("title");
			String slug = rs.getString("slug");
			String thumnail = rs.getString("thumbnail");
			String content = rs.getString("content");
			String fullname = rs.getString("full_name");
			String namecategory = rs.getString("name");
			String status =  rs.getString("status");
			Date createat = rs.getDate("created_at");
			int categoryId = rs.getInt("category_id");
			
			
			ds.add(new PostBean(postId, title, slug, thumnail, content, fullname, namecategory, categoryId, status, createat)); 
			
		}
		rs.close();
		cmd.close();
		cn.close();
		return ds;
	}
	
	
	
	
	
	public int thembai( String title, String thumnail, String content, int userId, int categoryId) throws Exception{
		String slug = toSlug(title);
		KetNoi();
		String sql = "insert into posts(title, slug, thumbnail, content, user_id, category_id, status)\r\n"
				+ "values(?, ?, ?, ?, ?, ?, N'Đang chờ duyệt')";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, title);
		cmd.setString(2, slug);
		cmd.setString(3, thumnail);
		cmd.setString(4, content);
		cmd.setInt(5, userId);
		cmd.setInt(6, categoryId);
		
		int kq = cmd.executeUpdate();
		cmd.close();
		cn.close();
		return kq;
		
	}
	
	public int updatebai(int post_id, String title, String thumbnail, String content, int categoryId) throws Exception {
	    // Tạo slug từ tiêu đề
	    String slug = toSlug(title);

	    // Kết nối CSDL
	    KetNoi();

	    // Câu lệnh UPDATE thay vì INSERT
	    String sql = "UPDATE posts " +
	                 "SET title = ?, slug = ?, thumbnail = ?, content = ?, category_id = ? " +
	                 "WHERE post_id = ?";

	    PreparedStatement cmd = cn.prepareStatement(sql);
	    cmd.setString(1, title);
	    cmd.setString(2, slug);
	    cmd.setString(3, thumbnail);
	    cmd.setString(4, content);
	    cmd.setInt(5, categoryId);
	    cmd.setInt(6, post_id);

	    int kq = cmd.executeUpdate();

	    cmd.close();
	    cn.close();

	    return kq; // Trả về số dòng bị ảnh hưởng (1 nếu thành công)
	}
	
	public int duyetBai(int post_id) throws Exception {
	    // Kết nối CSDL
	    KetNoi();

	    // Câu lệnh UPDATE thay vì INSERT
	    String sql = "UPDATE posts " +
	                 "SET status = N'Đã duyệt' " +
	                 "WHERE post_id = ?";

	    PreparedStatement cmd = cn.prepareStatement(sql);
	    cmd.setInt(1, post_id);

	    int kq = cmd.executeUpdate();

	    cmd.close();
	    cn.close();

	    return kq; // Trả về số dòng bị ảnh hưởng (1 nếu thành công)
	}

	public int deletebai(int post_id) throws Exception {
	    KetNoi(); // Kết nối CSDL

	    String sql = "DELETE FROM posts WHERE post_id = ?";
	    PreparedStatement cmd = cn.prepareStatement(sql);
	    cmd.setInt(1, post_id);

	    int kq = cmd.executeUpdate(); // Trả về số dòng bị xóa (1 nếu thành công)

	    cmd.close();
	    cn.close();

	    return kq;
	}

	
	public ArrayList<PostBean> getDS(int userId) throws Exception{
		KetNoi();
		String sql = "SELECT \r\n"
				+ "    p.*, \r\n"
				+ "    u.full_name, \r\n"
				+ "    c.name,\r\n"
				+ "    CASE \r\n"
				+ "        WHEN EXISTS (\r\n"
				+ "            SELECT 1 \r\n"
				+ "            FROM likes l \r\n"
				+ "            WHERE l.target_id = p.post_id \r\n"
				+ "              AND ? <> -1 and l.user_id = ?\r\n"
				+ "        ) \r\n"
				+ "        THEN 1 \r\n"
				+ "        ELSE 0 \r\n"
				+ "    END AS isLiked\r\n"
				+ "FROM posts p\r\n"
				+ "JOIN users u ON p.user_id = u.user_id\r\n"
				+ "JOIN categories c ON c.category_id = p.category_id;";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setInt(1, userId);
		cmd.setInt(2, userId);
		ResultSet rs = cmd.executeQuery();
		ArrayList<PostBean> ds = new ArrayList<>();
		while(rs.next()) {
			int postId = rs.getInt("post_id");
			String title = rs.getString("title");
			String slug = rs.getString("slug");
			String thumnail = rs.getString("thumbnail");
			String content = rs.getString("content");
			String fullname = rs.getString("full_name");
			String namecategory = rs.getString("name");
			String status =  rs.getString("status");
			Date createat = rs.getDate("created_at");
			int categoryId = rs.getInt("category_id");
			Boolean like = rs.getInt("isLiked") == 0 ? false : true;
			
			ds.add(new PostBean(postId, title, slug, thumnail, content, fullname, namecategory, status, createat, categoryId, like)); 
			
		}
		rs.close();
		cmd.close();
		cn.close();
		return ds;
	}
	
	
	public PostBean getBySlug(String slug, int userId) throws Exception {
	    KetNoi();
	    String sql = "SELECT \r\n"
	    		+ "    p.*, \r\n"
	    		+ "    u.full_name, \r\n"
	    		+ "    c.name,\r\n"
	    		+ "    CASE \r\n"
	    		+ "        WHEN EXISTS (\r\n"
	    		+ "            SELECT 1 \r\n"
	    		+ "            FROM likes l \r\n"
	    		+ "            WHERE l.target_id = p.post_id \r\n"
	    		+ "              AND ? <> -1  and l.user_id = ?\r\n"
	    		+ "        ) \r\n"
	    		+ "        THEN 1 \r\n"
	    		+ "        ELSE 0 \r\n"
	    		+ "    END AS isLiked\r\n"
	    		+ "FROM posts p\r\n"
	    		+ "JOIN users u ON p.user_id = u.user_id\r\n"
	    		+ "JOIN categories c ON c.category_id = p.category_id  " +
	                 "WHERE p.slug = ?";

	    PreparedStatement cmd = cn.prepareStatement(sql);
	    cmd.setInt(1, userId);
	    cmd.setInt(2, userId);
	    cmd.setString(3, slug);
	    ResultSet rs = cmd.executeQuery();

	    PostBean post = null;
	    if (rs.next()) {
	        int postId = rs.getInt("post_id");
	        String title = rs.getString("title");
	        String thumbnail = rs.getString("thumbnail");
	        String content = rs.getString("content");
	        String fullname = rs.getString("full_name");
	        String namecategory = rs.getString("name");
	        String status = rs.getString("status");
	        Date createat = rs.getDate("created_at");
	        int categoryId = rs.getInt("category_id");
	        Boolean like = rs.getInt("isLiked") == 0 ? false : true;
	        
	        post = new PostBean(postId, title, slug, thumbnail, content, fullname, namecategory, status, createat, categoryId, like);
	    }

	    rs.close();
	    cmd.close();
	    cn.close();
	    return post;
	}
	
	public PostBean getById(long post_id) throws Exception {
	    KetNoi();
	    String sql = "select *\r\n"
	    		+ "from posts p join categories c on p.category_id = c.category_id\r\n"
	    		+ "join users u on u.user_id = p.user_id\r\n"
	    		+ "where p.post_id = ?";

	    PreparedStatement cmd = cn.prepareStatement(sql);
	   
	    cmd.setLong(1, post_id);
	    ResultSet rs = cmd.executeQuery();

	    PostBean post = null;
	    if (rs.next()) {
	        int postId = rs.getInt("post_id");
	        String title = rs.getString("title");
	        String slug = rs.getString("slug");
	        String thumbnail = rs.getString("thumbnail");
	        String content = rs.getString("content");
	        String fullname = rs.getString("full_name");
	        String namecategory = rs.getString("name");
	        String status = rs.getString("status");
	        Date createat = rs.getDate("created_at");
	        int categoryId = rs.getInt("category_id");
//	        Boolean like = rs.getInt("like_id") == 0 ? false : true;
	        
	        post = new PostBean(postId, title, slug, thumbnail, content, fullname, namecategory, status, createat, categoryId, false);
	    }

	    rs.close();
	    cmd.close();
	    cn.close();
	    return post;
	}

	
	public ArrayList<PostBean> getDSByUser(int userId) throws Exception{
		KetNoi();
		String sql = "SELECT \r\n"
				+ "    p.*, \r\n"
				+ "    u.full_name, \r\n"
				+ "    c.name,\r\n"
				+ "    CASE \r\n"
				+ "        WHEN EXISTS (\r\n"
				+ "            SELECT 1 \r\n"
				+ "            FROM likes l \r\n"
				+ "            WHERE l.target_id = p.post_id \r\n"
				+ "              AND ? <> -1  and l.user_id = ?\r\n"
				+ "        ) \r\n"
				+ "        THEN 1 \r\n"
				+ "        ELSE 0 \r\n"
				+ "    END AS isLiked\r\n"
				+ "FROM posts p\r\n"
				+ "JOIN users u ON p.user_id = u.user_id\r\n"
				+ "JOIN categories c ON c.category_id = p.category_id  where p.user_id = ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setInt(1, userId);
		cmd.setInt(2, userId);
		cmd.setInt(3, userId);
		ResultSet rs = cmd.executeQuery();
		ArrayList<PostBean> ds = new ArrayList<>();
		while(rs.next()) {
			int postId = rs.getInt("post_id");
			String title = rs.getString("title");
			String slug = rs.getString("slug");
			String thumnail = rs.getString("thumbnail");
			String content = rs.getString("content");
			String fullname = rs.getString("full_name");
			String namecategory = rs.getString("name");
			String status =  rs.getString("status");
			Date createat = rs.getDate("created_at");
			int categoryId = rs.getInt("category_id");
			Boolean like = rs.getInt("isLiked") == 0 ? false : true;
	        
			ds.add(new PostBean(postId, title, slug, thumnail, content, fullname, namecategory, status, createat, categoryId, like)); 
			
		}
		rs.close();
		cmd.close();
		cn.close();
		return ds;
	}
	
	
	public ArrayList<PostBean> getDSByCategory(String slug, int userId) throws Exception{
		KetNoi();
		String sql = "SELECT \r\n"
				+ "    p.*, \r\n"
				+ "    u.full_name, \r\n"
				+ "    c.name,\r\n"
				+ "    CASE \r\n"
				+ "        WHEN EXISTS (\r\n"
				+ "            SELECT 1 \r\n"
				+ "            FROM likes l \r\n"
				+ "            WHERE l.target_id = p.post_id \r\n"
				+ "              AND ? <> -1  and l.user_id = ?\r\n"
				+ "        ) \r\n"
				+ "        THEN 1 \r\n"
				+ "        ELSE 0 \r\n"
				+ "    END AS isLiked\r\n"
				+ "FROM posts p\r\n"
				+ "JOIN users u ON p.user_id = u.user_id\r\n"
				+ "JOIN categories c ON c.category_id = p.category_id  where c.slug = ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setInt(1, userId);
		cmd.setInt(2, userId);
		cmd.setString(3, slug);
		ResultSet rs = cmd.executeQuery();
		ArrayList<PostBean> ds = new ArrayList<>();
		while(rs.next()) {
			int postId = rs.getInt("post_id");
			String title = rs.getString("title");
			String slugNew = rs.getString("slug");
			String thumnail = rs.getString("thumbnail");
			String content = rs.getString("content");
			String fullname = rs.getString("full_name");
			String namecategory = rs.getString("name");
			String status =  rs.getString("status");
			Date createat = rs.getDate("created_at");
			int categoryId = rs.getInt("category_id");
			Boolean like = rs.getInt("isLiked") == 0 ? false : true;
	        
			ds.add(new PostBean(postId, title, slugNew, thumnail, content, fullname, namecategory, status, createat, categoryId, like)); 
			
		}
		rs.close();
		cmd.close();
		cn.close();
		return ds;
	}
	
//	public ArrayList<PostBean> getSuggestedPosts(int categoryId, int postId) throws Exception {
//	    KetNoi();
//	    String sql = """
//	        SELECT 
//	            post_id,
//	            title,
//	            thumbnail,
//	            slug,
//	            created_at
//	        FROM posts
//	        WHERE category_id = ?
//	          AND post_id <> ?
//	        ORDER BY created_at DESC
//	        LIMIT 5
//	        """;
//
//	    PreparedStatement cmd = cn.prepareStatement(sql);
//	    cmd.setInt(1, categoryId);
//	    cmd.setInt(2, postId);
//
//	    ResultSet rs = cmd.executeQuery();
//	    ArrayList<PostBean> list = new ArrayList<>();
//
//	    while (rs.next()) {
//	        list.add(new PostBean(
//	            rs.getInt("post_id"),
//	            rs.getString("title"),
//	            rs.getString("thumbnail"),
//	            rs.getString("slug"),
//	            rs.getDate("created_at")
//	        ));
//	    }
//
//	    rs.close();
//	    cmd.close();
//	    cn.close();
//
//	    return list;
//	}

	
	public ArrayList<PostBean> searchNews(String search, int userId) throws Exception{
		KetNoi();
		String sql = "SELECT \r\n"
				+ "    p.*, \r\n"
				+ "    u.full_name, \r\n"
				+ "    c.name,\r\n"
				+ "    CASE \r\n"
				+ "        WHEN EXISTS (\r\n"
				+ "            SELECT 1 \r\n"
				+ "            FROM likes l \r\n"
				+ "            WHERE l.target_id = p.post_id \r\n"
				+ "              AND ? <> -1  and l.user_id = ?\r\n"
				+ "        ) \r\n"
				+ "        THEN 1 \r\n"
				+ "        ELSE 0 \r\n"
				+ "    END AS isLiked\r\n"
				+ "FROM posts p\r\n"
				+ "JOIN users u ON p.user_id = u.user_id\r\n"
				+ "JOIN categories c ON c.category_id = p.category_id  where ? is null or ? = '' or Lower(title) like ? or Lower(content) like ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setInt(1, userId);
		cmd.setInt(2, userId);
		cmd.setString(3, search);
		cmd.setString(4, search);
		cmd.setString(5, search);
		cmd.setString(6, search);
		ResultSet rs = cmd.executeQuery();
		ArrayList<PostBean> ds = new ArrayList<>();
		while(rs.next()) {
			int postId = rs.getInt("post_id");
			String title = rs.getString("title");
			String slug = rs.getString("slug");
			String thumnail = rs.getString("thumbnail");
			String content = rs.getString("content");
			String fullname = rs.getString("full_name");
			String namecategory = rs.getString("name");
			String status =  rs.getString("status");
			Date createat = rs.getDate("created_at");
			int categoryId = rs.getInt("category_id");
			Boolean like = rs.getInt("isLiked") == 0 ? false : true;
	        
			ds.add(new PostBean(postId, title, slug, thumnail, content, fullname, namecategory, status, createat, categoryId, like)); 
			
		}
		rs.close();
		cmd.close();
		cn.close();
		return ds;
	}
	
	public ArrayList<PostBean> searchNewsByEditor(String search, int userId) throws Exception{
		KetNoi();
		String sql = "SELECT \r\n"
				+ "    p.*, \r\n"
				+ "    u.full_name, \r\n"
				+ "    c.name "
				+ "FROM posts p\r\n"
				+ "JOIN users u ON p.user_id = u.user_id\r\n"
				+ "JOIN categories c ON c.category_id = p.category_id  where p.user_id = ? And (? is null or ? = '' or Lower(title) like ? or Lower(content) like ?)";
		PreparedStatement cmd = cn.prepareStatement(sql);
		
		cmd.setInt(1, userId);
		cmd.setString(2, search);
		cmd.setString(3, search);
		cmd.setString(4, search);
		cmd.setString(5, search);
		ResultSet rs = cmd.executeQuery();
		ArrayList<PostBean> ds = new ArrayList<>();
		while(rs.next()) {
			int postId = rs.getInt("post_id");
			String title = rs.getString("title");
			String slug = rs.getString("slug");
			String thumnail = rs.getString("thumbnail");
			String content = rs.getString("content");
			String fullname = rs.getString("full_name");
			String namecategory = rs.getString("name");
			String status =  rs.getString("status");
			Date createat = rs.getDate("created_at");
			int categoryId = rs.getInt("category_id");
	        
			ds.add(new PostBean(postId, title, slug, thumnail, content, fullname, namecategory, categoryId, status, createat)); 
			
		}
		rs.close();
		cmd.close();
		cn.close();
		return ds;
	}
	
	public ArrayList<PostBean> getDSDaLike(int userId) throws Exception{
		KetNoi();
		String sql = "SELECT *\r\n"
				+ "FROM posts p\r\n"
				+ "JOIN users u ON p.user_id = u.user_id\r\n"
				+ "JOIN categories c ON c.category_id = p.category_id \r\n"
				+ "join likes l on p.post_id = l.target_id\r\n"
				+ "where l.user_id = ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setInt(1, userId);
		ResultSet rs = cmd.executeQuery();
		ArrayList<PostBean> ds = new ArrayList<>();
		while(rs.next()){
			int postId = rs.getInt("post_id");
			String title = rs.getString("title");
			String slug = rs.getString("slug");
			String thumnail = rs.getString("thumbnail");
			String content = rs.getString("content");
			String fullname = rs.getString("full_name");
			String namecategory = rs.getString("name");
			String status =  rs.getString("status");
			Date createat = rs.getDate("created_at");
			int categoryId = rs.getInt("category_id");
			Boolean like = rs.getInt("like_id") == 0 ? false : true;
	        
			ds.add(new PostBean(postId, title, slug, thumnail, content, fullname, namecategory, status, createat, categoryId, like)); 
			
		}
		return ds;
	}
	
	
	public ArrayList<PostBean> searchPosts(String keyword) throws Exception {
	    KetNoi();

	    String sql = "SELECT " +
	                 "p.*, " +
	                 "u.full_name, " +
	                 "c.name AS category_name " +
	                 "FROM posts p " +
	                 "JOIN users u ON p.user_id = u.user_id " +
	                 "JOIN categories c ON c.category_id = p.category_id " +
	                 "WHERE 1=1 ";

	    // Nếu có từ khóa thì thêm điều kiện LIKE
	    if (keyword != null && !keyword.trim().isEmpty()) {
	        sql += " AND (p.title LIKE ? OR u.full_name LIKE ?)";
	    }

	    PreparedStatement cmd = cn.prepareStatement(sql);

	    if (keyword != null && !keyword.trim().isEmpty()) {
	        String kw = "%" + keyword.trim() + "%";
	        cmd.setString(1, kw);
	        cmd.setString(2, kw);
	    }

	    ResultSet rs = cmd.executeQuery();
	    ArrayList<PostBean> ds = new ArrayList<>();

	    while (rs.next()) {
	        int postId = rs.getInt("post_id");
	        String title = rs.getString("title");
	        String slug = rs.getString("slug");
	        String thumbnail = rs.getString("thumbnail");
	        String content = rs.getString("content");
	        String fullname = rs.getString("full_name");
	        String categoryName = rs.getString("category_name");
	        String status = rs.getString("status");
	        Date createdAt = rs.getDate("created_at");
	        int categoryId = rs.getInt("category_id");

	        ds.add(new PostBean(postId, title, slug, thumbnail, content,
	                            fullname, categoryName, status, createdAt, categoryId, false));
	    }

	    rs.close();
	    cmd.close();
	    cn.close();

	    return ds;
	}

	
	public static String toSlug(String input) {
        if (input == null) return null;

        // 1️⃣ Chuẩn hóa Unicode (tách dấu ra khỏi ký tự)
        String normalized = Normalizer.normalize(input, Normalizer.Form.NFD);

        // 2️⃣ Loại bỏ dấu tiếng Việt (các ký tự tổ hợp)
        String noAccent = normalized.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");

        // 3️⃣ Chuyển về chữ thường
        noAccent = noAccent.toLowerCase();

        // 4️⃣ Loại bỏ ký tự không phải chữ, số, hoặc khoảng trắng
        noAccent = noAccent.replaceAll("[^a-z0-9\\s-]", "");

        // 5️⃣ Thay tất cả khoảng trắng hoặc dấu gạch nối liền nhau bằng 1 dấu '-'
        noAccent = noAccent.trim().replaceAll("[\\s-]+", "-");

        return noAccent;
    }
}
