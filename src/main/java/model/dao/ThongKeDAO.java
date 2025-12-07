package model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import dungchung.DungChung;

public class ThongKeDAO {
	Connection cn;

	public void KetNoi() throws Exception {
		// Nạp database driver

		Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		cn = DriverManager.getConnection(DungChung.url, DungChung.un, DungChung.pass);
	}
	
	public Map<String, Integer> getDashBoard() throws Exception{
		KetNoi();
		
		String sql = "SELECT \r\n"
				+ "    u.TongUser,\r\n"
				+ "    u.BiKhoa,\r\n"
				+ "    u.HoatDong,\r\n"
				+ "    p.TongPost,\r\n"
				+ "    p.DangChoDuyet,\r\n"
				+ "    p.DaDuyet\r\n"
				+ "FROM \r\n"
				+ "    (\r\n"
				+ "        SELECT\r\n"
				+ "            COUNT(*) AS TongUser,\r\n"
				+ "            SUM(CASE WHEN status = 1 THEN 1 ELSE 0 END) AS HoatDong,\r\n"
				+ "            SUM(CASE WHEN status = 2 THEN 1 ELSE 0 END) AS BiKhoa\r\n"
				+ "        FROM users\r\n"
				+ "		where status <> 0\r\n"
				+ "    ) AS u\r\n"
				+ "	CROSS JOIN\r\n"
				+ "    (\r\n"
				+ "        SELECT\r\n"
				+ "            COUNT(*) AS TongPost,\r\n"
				+ "            SUM(CASE WHEN status = N'Đang chờ duyệt' THEN 1 ELSE 0 END) AS DangChoDuyet,\r\n"
				+ "            SUM(CASE WHEN status = N'Đã duyệt' THEN 1 ELSE 0 END) AS DaDuyet\r\n"
				+ "        FROM posts\r\n"
				+ "    ) AS p;\r\n";
		
		PreparedStatement cmd = cn.prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();
		Map<String, Integer> dashboard = new HashMap<>();

	    if (rs.next()) {
	        dashboard.put("TongUser", rs.getInt("TongUser"));
	        dashboard.put("BiKhoa", rs.getInt("BiKhoa"));
	        dashboard.put("HoatDong", rs.getInt("HoatDong"));
	        dashboard.put("TongPost", rs.getInt("TongPost"));
	        dashboard.put("DangChoDuyet", rs.getInt("DangChoDuyet"));
	        dashboard.put("DaDuyet", rs.getInt("DaDuyet"));
	    }

	    rs.close();
	    cmd.close();
	    cn.close();

	    return dashboard;
	}

	public ArrayList<Map<String, Object>> thongKeBaiTheoNam(int startYear, int endYear) throws Exception {
	    ArrayList<Map<String, Object>> list = new ArrayList<>();
	    KetNoi(); // Hàm tự viết của bạn để mở kết nối SQL Server

	    String sql = """
	        WITH NamCTE AS (
	            SELECT ? AS Nam
	            UNION ALL
	            SELECT Nam + 1 FROM NamCTE WHERE Nam + 1 <= ?
	        )
	        SELECT 
	            n.Nam,
	            ISNULL(COUNT(p.post_id), 0) AS TongBai
	        FROM NamCTE n
	        LEFT JOIN posts p ON YEAR(p.created_at) = n.Nam
	        GROUP BY n.Nam
	        ORDER BY n.Nam
	        OPTION (MAXRECURSION 0);
	    """;

	    PreparedStatement cmd = cn.prepareStatement(sql);
	    cmd.setInt(1, startYear);
	    cmd.setInt(2, endYear);

	    ResultSet rs = cmd.executeQuery();
	    while (rs.next()) {
	        Map<String, Object> item = new HashMap<>();
	        item.put("thoiGian", rs.getInt("Nam"));
	        item.put("soBai", rs.getInt("TongBai"));
	        list.add(item);
	    }

	    rs.close();
	    cmd.close();
	    cn.close();
	    return list;
	}
	
	public ArrayList<Map<String, Object>> thongKeUserTheoNam(int startYear, int endYear) throws Exception {
	    ArrayList<Map<String, Object>> list = new ArrayList<>();
	    KetNoi(); // Hàm tự viết của bạn để mở kết nối SQL Server

	    String sql = """
	        WITH NamCTE AS (
	            SELECT ? AS Nam
	            UNION ALL
	            SELECT Nam + 1 FROM NamCTE WHERE Nam + 1 <= ?
	        )
	        SELECT 
	            n.Nam,
	            ISNULL(COUNT(u.user_id), 0) AS TongUser
	        FROM NamCTE n
	        LEFT JOIN users u ON YEAR(u.created_at) = n.Nam And u.status <> 0
	        
	        GROUP BY n.Nam
	        ORDER BY n.Nam
	        OPTION (MAXRECURSION 0);
	    """;

	    PreparedStatement cmd = cn.prepareStatement(sql);
	    cmd.setInt(1, startYear);
	    cmd.setInt(2, endYear);

	    ResultSet rs = cmd.executeQuery();
	    while (rs.next()) {
	        Map<String, Object> item = new HashMap<>();
	        item.put("thoiGian", rs.getInt("Nam"));
	        item.put("soTaiKhoan", rs.getInt("TongUser"));
	        list.add(item);
	    }

	    rs.close();
	    cmd.close();
	    cn.close();
	    return list;
	}
	
	public ArrayList<Map<String, Object>> thongKeDanhMucTheoNam(int startYear, int endYear) throws Exception {
	    ArrayList<Map<String, Object>> list = new ArrayList<>();
	    KetNoi(); // Hàm tự viết của bạn để mở kết nối SQL Server

	    String sql = """
	        SELECT TOP 10 
			    c.category_id,
			    c.name,
			    COUNT(p.post_id) AS total_posts
			FROM categories c
			LEFT JOIN posts p ON c.category_id = p.category_id and YEAR(p.created_at) >= ? AND YEAR(p.created_at) <= ?
			GROUP BY c.category_id, c.name
			ORDER BY total_posts DESC;


	    """;

	    PreparedStatement cmd = cn.prepareStatement(sql);
	    cmd.setInt(1, startYear);
	    cmd.setInt(2, endYear);

	    ResultSet rs = cmd.executeQuery();
	    while (rs.next()) {
	        Map<String, Object> item = new HashMap<>();
	        item.put("tenDanhMuc", rs.getString("name"));
	        item.put("soBai", rs.getInt("total_posts"));
	        list.add(item);
	    }

	    rs.close();
	    cmd.close();
	    cn.close();
	    return list;
	}
	
	public ArrayList<Map<String, Object>> thongKeSoBaiUserTheoNam(int startYear, int endYear) throws Exception {
	    ArrayList<Map<String, Object>> list = new ArrayList<>();
	    KetNoi(); // Hàm tự viết của bạn để mở kết nối SQL Server

	    String sql = """
	        select TOP 10 u.user_id,  u.full_name, COUNT(p.post_id) as SoBai
			from users u 
			left join posts p on u.user_id = p.user_id and YEAR(p.created_at) >= ? and YEAR(p.created_at) <= ?
			where u.status <> 0
			group by u.user_id, u.full_name
			order by SoBai Desc

	    """;

	    PreparedStatement cmd = cn.prepareStatement(sql);
	    cmd.setInt(1, startYear);
	    cmd.setInt(2, endYear);

	    ResultSet rs = cmd.executeQuery();
	    while (rs.next()) {
	        Map<String, Object> item = new HashMap<>();
	        item.put("tenUser", rs.getString("full_name"));
	        item.put("soBai", rs.getInt("SoBai"));
	        list.add(item);
	    }

	    rs.close();
	    cmd.close();
	    cn.close();
	    return list;
	}
	
	public ArrayList<Map<String, Object>> getThongKeBaiVietTheoThang(int year) throws Exception {
		ArrayList<Map<String, Object>> ds = new ArrayList<>();
	    KetNoi(); // Hàm này bạn đã có sẵn để mở kết nối DB

	    String sql = """
	        WITH ThangCTE AS (
	            SELECT 1 AS Thang
	            UNION ALL
	            SELECT Thang + 1 FROM ThangCTE WHERE Thang + 1 <= 12
	        )
	        SELECT 
	            t.Thang,
	            ISNULL(COUNT(p.post_id), 0) AS TongBai
	        FROM ThangCTE t
	        LEFT JOIN posts p 
	            ON MONTH(p.created_at) = t.Thang
	            AND YEAR(p.created_at) = ?
	        GROUP BY t.Thang
	        ORDER BY t.Thang
	        OPTION (MAXRECURSION 0);
	    """;

	    PreparedStatement cmd = cn.prepareStatement(sql);
	    cmd.setInt(1, year);

	    ResultSet rs = cmd.executeQuery();
	    while (rs.next()) {
	        int thang = rs.getInt("Thang");
	        int tongBai = rs.getInt("TongBai");
	        Map<String, Object> item = new HashMap<>();
	        item.put("thoiGian", thang);
	        item.put("soBai", tongBai);
	        ds.add(item);
	    }

	    rs.close();
	    cmd.close();
	    cn.close();

	    return ds;
	}
	
	public ArrayList<Map<String, Object>> getThongKeUserTheoThang(int year) throws Exception {
		ArrayList<Map<String, Object>> ds = new ArrayList<>();
	    KetNoi(); // Hàm này bạn đã có sẵn để mở kết nối DB

	    String sql = """
	        WITH ThangCTE AS (
	            SELECT 1 AS Thang
	            UNION ALL
	            SELECT Thang + 1 FROM ThangCTE WHERE Thang + 1 <= 12
	        )
	        SELECT 
	            t.Thang,
	            ISNULL(COUNT(u.user_id), 0) AS TongUser
	        FROM ThangCTE t
	        LEFT JOIN users u 
	            ON MONTH(u.created_at) = t.Thang
	            AND YEAR(u.created_at) = ? And u.status <> 0
	        GROUP BY t.Thang
	        ORDER BY t.Thang
	        OPTION (MAXRECURSION 0);
	    """;

	    PreparedStatement cmd = cn.prepareStatement(sql);
	    cmd.setInt(1, year);

	    ResultSet rs = cmd.executeQuery();
	    while (rs.next()) {
	        int thang = rs.getInt("Thang");
	        int tongBai = rs.getInt("TongUser");
	        Map<String, Object> item = new HashMap<>();
	        item.put("thoiGian", thang);
	        item.put("soTaiKhoan", tongBai);
	        ds.add(item);
	    }

	    rs.close();
	    cmd.close();
	    cn.close();

	    return ds;
	}
	
	public ArrayList<Map<String, Object>> getThongKeDanhMucTheoThang(int year) throws Exception {
		ArrayList<Map<String, Object>> ds = new ArrayList<>();
	    KetNoi(); // Hàm này bạn đã có sẵn để mở kết nối DB

	    String sql = """
	       SELECT TOP 10 
			    c.category_id,
			    c.name,
			    COUNT(p.post_id) AS total_posts
			FROM categories c
			LEFT JOIN posts p ON c.category_id = p.category_id and YEAR(p.created_at) = ?
			GROUP BY c.category_id, c.name
			ORDER BY total_posts DESC;

	    """;

	    PreparedStatement cmd = cn.prepareStatement(sql);
	    cmd.setInt(1, year);

	    ResultSet rs = cmd.executeQuery();
	    while (rs.next()) {
	        String tenDanhMuc = rs.getString("name");
	        int tongBai = rs.getInt("total_posts");
	        Map<String, Object> item = new HashMap<>();
	        item.put("tenDanhMuc", tenDanhMuc);
	        item.put("soBai", tongBai);
	        ds.add(item);
	    }

	    rs.close();
	    cmd.close();
	    cn.close();

	    return ds;
	}
	
	public ArrayList<Map<String, Object>> getThongKeBaiVietUserTheoThang(int year) throws Exception {
		ArrayList<Map<String, Object>> ds = new ArrayList<>();
	    KetNoi(); // Hàm này bạn đã có sẵn để mở kết nối DB

	    String sql = """
	       select TOP 10 u.user_id,  u.full_name, COUNT(p.post_id) as SoBai
			from users u 
			left join posts p on u.user_id = p.user_id and YEAR(p.created_at) >= ?
			where u.status <> 0
			group by u.user_id, u.full_name
			order by SoBai Desc

	    """;

	    PreparedStatement cmd = cn.prepareStatement(sql);
	    cmd.setInt(1, year);

	    ResultSet rs = cmd.executeQuery();
	    while (rs.next()) {
	        String tenUser = rs.getString("full_name");
	        int tongBai = rs.getInt("SoBai");
	        Map<String, Object> item = new HashMap<>();
	        item.put("tenUser", tenUser);
	        item.put("soBai", tongBai);
	        ds.add(item);
	    }

	    rs.close();
	    cmd.close();
	    cn.close();

	    return ds;
	}


	public ArrayList<Map<String, Object>> getThongKeBaiVietTheoNgay(java.sql.Date startDate, java.sql.Date endDate) throws Exception {
		ArrayList<Map<String, Object>> ds = new ArrayList<>();
	    KetNoi(); // Gọi hàm mở kết nối bạn đã có sẵn

	    String sql = """
	        ;WITH DateRange AS (
	            SELECT ? AS Ngay
	            UNION ALL
	            SELECT DATEADD(DAY, 1, Ngay)
	            FROM DateRange
	            WHERE DATEADD(DAY, 1, Ngay) <= ?
	        )
	        SELECT 
	            d.Ngay,
	            ISNULL(COUNT(p.post_id), 0) AS SoBaiDang
	        FROM DateRange d
	        LEFT JOIN posts p ON CAST(p.created_at AS DATE) = d.Ngay
	        GROUP BY d.Ngay
	        ORDER BY d.Ngay
	        OPTION (MAXRECURSION 0);
	    """;

	    PreparedStatement cmd = cn.prepareStatement(sql);
	    cmd.setDate(1, startDate);
	    cmd.setDate(2, endDate);

	    ResultSet rs = cmd.executeQuery();
	    while (rs.next()) {
	        Date ngay = rs.getDate("Ngay");
	        int soBaiDang = rs.getInt("SoBaiDang");
	        Map<String, Object> item = new HashMap<>();
	        item.put("thoiGian", ngay);
	        item.put("soBai", soBaiDang);
	        ds.add(item);
	    }

	    rs.close();
	    cmd.close();
	    cn.close();

	    return ds;
	}
	
	public ArrayList<Map<String, Object>> getThongKeUserTheoNgay(java.sql.Date startDate, java.sql.Date endDate) throws Exception {
		ArrayList<Map<String, Object>> ds = new ArrayList<>();
	    KetNoi(); // Gọi hàm mở kết nối bạn đã có sẵn

	    String sql = """
	        ;WITH DateRange AS (
	            SELECT ? AS Ngay
	            UNION ALL
	            SELECT DATEADD(DAY, 1, Ngay)
	            FROM DateRange
	            WHERE DATEADD(DAY, 1, Ngay) <= ?
	        )
	        SELECT 
	            d.Ngay,
	            ISNULL(COUNT(u.user_id), 0) AS TongUser
	        FROM DateRange d
	        LEFT JOIN users u ON CAST(u.created_at AS DATE) = d.Ngay And u.status <> 0
	        GROUP BY d.Ngay
	        ORDER BY d.Ngay
	        OPTION (MAXRECURSION 0);
	    """;

	    PreparedStatement cmd = cn.prepareStatement(sql);
	    cmd.setDate(1, startDate);
	    cmd.setDate(2, endDate);

	    ResultSet rs = cmd.executeQuery();
	    while (rs.next()) {
	        Date ngay = rs.getDate("Ngay");
	        int soBaiDang = rs.getInt("TongUser");
	        Map<String, Object> item = new HashMap<>();
	        item.put("thoiGian", ngay);
	        item.put("soTaiKhoan", soBaiDang);
	        ds.add(item);
	    }

	    rs.close();
	    cmd.close();
	    cn.close();

	    return ds;
	}
	
	
	public ArrayList<Map<String, Object>> getThongKeDanhMucTheoNgay(java.sql.Date startDate, java.sql.Date endDate) throws Exception {
		ArrayList<Map<String, Object>> ds = new ArrayList<>();
	    KetNoi(); // Gọi hàm mở kết nối bạn đã có sẵn

	    String sql = """
	        SELECT TOP 10 
			    c.category_id,
			    c.name,
			    COUNT(p.post_id) AS total_posts
			FROM categories c
			LEFT JOIN posts p ON c.category_id = p.category_id and p.created_at >= ? and p.created_at <= ?
			GROUP BY c.category_id, c.name
			ORDER BY total_posts DESC;

	    """;

	    PreparedStatement cmd = cn.prepareStatement(sql);
	    cmd.setDate(1, startDate);
	    cmd.setDate(2, endDate);

	    ResultSet rs = cmd.executeQuery();
	    while (rs.next()) {
	        String tenDanhMuc = rs.getString("name");
	        int soBaiDang = rs.getInt("total_posts");
	        Map<String, Object> item = new HashMap<>();
	        item.put("tenDanhMuc", tenDanhMuc);
	        item.put("soBai", soBaiDang);
	        ds.add(item);
	    }

	    rs.close();
	    cmd.close();
	    cn.close();

	    return ds;
	}
	
	public ArrayList<Map<String, Object>> getThongKeBaiVietUserTheoNgay(java.sql.Date startDate, java.sql.Date endDate) throws Exception {
		ArrayList<Map<String, Object>> ds = new ArrayList<>();
	    KetNoi(); // Gọi hàm mở kết nối bạn đã có sẵn

	    String sql = """
	        select TOP 10 u.user_id,  u.full_name, COUNT(p.post_id) as SoBai
			from users u 
			left join posts p on u.user_id = p.user_id and p.created_at >= ? and p.created_at <= ?
			where u.status <> 0
			group by u.user_id, u.full_name
			order by SoBai Desc

	    """;

	    PreparedStatement cmd = cn.prepareStatement(sql);
	    cmd.setDate(1, startDate);
	    cmd.setDate(2, endDate);

	    ResultSet rs = cmd.executeQuery();
	    while (rs.next()) {
	        String tenUser = rs.getString("full_name");
	        int soBaiDang = rs.getInt("SoBai");
	        Map<String, Object> item = new HashMap<>();
	        item.put("tenUser", tenUser);
	        item.put("soBai", soBaiDang);
	        ds.add(item);
	    }

	    rs.close();
	    cmd.close();
	    cn.close();

	    return ds;
	}


}
