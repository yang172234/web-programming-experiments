package com.demo.dao;

import com.demo.vo.Category;
import java.util.List;

public interface CategoryDao {
    // 添加分类
    public void add(Category category);

    // 删除分类
    public void delete(Category category);

    // 查询所有分类
    public List<Category> findAll();

    // 根据ID查询分类
    public Category findById(int id);
}