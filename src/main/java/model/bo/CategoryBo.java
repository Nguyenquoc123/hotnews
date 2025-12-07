package model.bo;

import java.util.ArrayList;

import model.bean.Category;
import model.dao.CategoryDao;

public class CategoryBo {
	CategoryDao ct = new CategoryDao();
	
	public ArrayList<Category> getDs() throws Exception{
		return ct.getAllCategories();
	}
	
	public boolean themCategory(Category c) throws Exception{
		return ct.addCategory(c);
	}
	
	public boolean suaCategory(Category c) throws Exception{
		return ct.updateCategory(c);
	}
	
	public boolean xoaCategory(int id) throws Exception{
		return ct.deleteCategory(id);
	}
	
	public Category timDanhMuc(int id) throws Exception{
		return ct.timDanhMuc(id);
	}
	
	 public ArrayList<Category> timKiemDanhMuc(String keyword) throws Exception {
		 return ct.timKiemDanhMuc(keyword);
	 }
}
