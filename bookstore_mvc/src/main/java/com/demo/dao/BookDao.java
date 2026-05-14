package com.demo.dao;

import com.demo.vo.Book;
import java.util.List;

public interface BookDao {
    // 添加书籍
    public void add(Book book);

    // 删除书籍
    public void delete(Book book);

    // 查询所有书籍
    public List<Book> findAll();

    // 根据分类ID查询书籍
    public List<Book> getBookByCategory(int categoryId);

    // 根据ID查询书籍
    public Book findById(int id);
}