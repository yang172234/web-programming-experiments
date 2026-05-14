package com.demo.service;

import com.demo.dao.BookDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    private String bookId;
    private BookDao bookDao;

    // 无参构造
    public BookService() {
        System.out.println("BookService无参构造方法执行");
    }

    // 有参构造
    public BookService(String bookId) {
        this.bookId = bookId;
        System.out.println("BookService有参构造方法执行，bookId=" + bookId);
    }

    // Setter方法（用于Setter注入）
    public void setBookDao(BookDao bookDao) {
        this.bookDao = bookDao;
    }

    // 使用注解自动注入
    @Autowired
    public void setBookDao2(BookDao bookDao) {
        this.bookDao = bookDao;
    }

    public void addBook() {
        System.out.println("添加图书，图书ID：" + bookId);
        if (bookDao != null) {
            bookDao.save();
        }
    }
}