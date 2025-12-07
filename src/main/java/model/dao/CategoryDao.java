package model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import dungchung.DungChung;
import model.bean.Category;

public class CategoryDao {
	Connection cn;

	public void KetNoi() throws Exception {
		// Nạp database driver

		Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		cn = DriverManager.getConnection(DungChung.url, DungChung.un, DungChung.pass);
	}
	
	// 🟢 Thêm category
    public boolean addCategory(Category c) throws Exception {
        KetNoi();
        String sql = "INSERT INTO categories(name, slug) VALUES (?, ?)";
        PreparedStatement cmd = cn.prepareStatement(sql);
        cmd.setString(1, c.getName());
        cmd.setString(2, c.getSlug());
        int rows = cmd.executeUpdate();
        cmd.close();
        cn.close();
        return rows > 0;
    }

    // 🟡 Sửa category
    public boolean updateCategory(Category c) throws Exception {
        KetNoi();
        String sql = "UPDATE categories SET name = ?, slug = ? WHERE category_id = ?";
        PreparedStatement cmd = cn.prepareStatement(sql);
        cmd.setString(1, c.getName());
        cmd.setString(2, c.getSlug());
        cmd.setInt(3, c.getId());
        int rows = cmd.executeUpdate();
        cmd.close();
        cn.close();
        return rows > 0;
    }

    // 🔴 Xóa category
    public boolean deleteCategory(int id) throws Exception {
        KetNoi();
        String sql = "DELETE FROM categories WHERE category_id = ?";
        PreparedStatement cmd = cn.prepareStatement(sql);
        cmd.setInt(1, id);
        int rows = cmd.executeUpdate();
        cmd.close();
        cn.close();
        return rows > 0;
    }

    // 🔵 Lấy danh sách category
    public ArrayList<Category> getAllCategories() throws Exception {
        KetNoi();
        ArrayList<Category> list = new ArrayList<>();
        String sql = "SELECT * FROM categories";
        PreparedStatement cmd = cn.prepareStatement(sql);
        ResultSet rs = cmd.executeQuery();

        while (rs.next()) {
            Category c = new Category(
                rs.getInt("category_id"),
                rs.getString("name"),
                rs.getString("slug")
            );
            list.add(c);
        }

        rs.close();
        cmd.close();
        cn.close();
        return list;
    }
    
    public Category timDanhMuc(int id) throws Exception{
    	KetNoi();
    	String sql = "select * from categories where category_id = ?";
    	PreparedStatement cmd = cn.prepareStatement(sql);
    	cmd.setInt(1, id);
    	ResultSet rs = cmd.executeQuery();
    	Category ct = null;
    	if(rs.next()) {
    		ct = new Category(rs.getInt("category_id"), rs.getString("name"), rs.getString("slug"));
    	}
    	return ct;
    }
    
    public ArrayList<Category> timKiemDanhMuc(String keyword) throws Exception {
        KetNoi();
        String sql = "SELECT * FROM categories WHERE name LIKE ?";
        PreparedStatement cmd = cn.prepareStatement(sql);
        cmd.setString(1, "%" + keyword + "%");

        ResultSet rs = cmd.executeQuery();
        ArrayList<Category> ds = new ArrayList<>();

        while (rs.next()) {
            int id = rs.getInt("category_id");
            String name = rs.getString("name");
            String slug = rs.getString("slug");

            ds.add(new Category(id, name, slug));
        }

        rs.close();
        cmd.close();
        cn.close();
        return ds;
    }

}
