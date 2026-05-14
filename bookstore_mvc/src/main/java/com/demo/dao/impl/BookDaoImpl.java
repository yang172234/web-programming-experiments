package com.demo.dao.impl;

import com.demo.dao.BookDao;
import com.demo.dao.JDBCUtil;
import com.demo.vo.Book;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDaoImpl implements BookDao {

    @Override
    public void add(Book book) {
        // 暂不实现
    }

    @Override
    public void delete(Book book) {
        // 暂不实现
    }

    @Override
    public List<Book> findAll() {
        // 暂不实现
        return null;
    }

    @Override
    public List<Book> getBookByCategory(int categoryId) {
        List<Book> list = new ArrayList<>();
        Connection conn = JDBCUtil.getConnection();
        try {
            String sql = "select id, name, author, price, description from book where category_id = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, categoryId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Book book = new Book();
                book.setId(rs.getInt("id"));
                book.setName(rs.getString("name"));
                book.setAuthor(rs.getString("author"));
                book.setPrice(rs.getDouble("price"));
                book.setDescription(rs.getString("description"));
                list.add(book);
            }
            rs.close();
            pstmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(conn);
        }
        return list;
    }

    @Override
    public Book findById(int id) {
        // 暂不实现
        return null;
    }
}