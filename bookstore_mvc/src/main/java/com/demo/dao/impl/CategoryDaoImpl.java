package com.demo.dao.impl;

import com.demo.dao.CategoryDao;
import com.demo.dao.JDBCUtil;
import com.demo.vo.Category;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoryDaoImpl implements CategoryDao {

    @Override
    public void add(Category category) {
        // 暂不实现
    }

    @Override
    public void delete(Category category) {
        // 暂不实现
    }

    @Override
    public List<Category> findAll() {
        List<Category> list = new ArrayList<>();
        Connection conn = JDBCUtil.getConnection();
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("select id, name, description from category");
            while (rs.next()) {
                Category c = new Category();
                c.setId(rs.getInt("id"));
                c.setName(rs.getString("name"));
                c.setDescription(rs.getString("description"));
                list.add(c);
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(conn);
        }
        return list;
    }

    @Override
    public Category findById(int id) {
        // 暂不实现
        return null;
    }
}