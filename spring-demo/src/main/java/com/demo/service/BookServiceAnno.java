package com.demo.service;

import com.demo.dao.BookDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service  // 等价于 <bean id="bookServiceAnno" class="..."/>
public class BookServiceAnno {

    @Autowired  // 自动注入
    private BookDao bookDao;

    public void addBook() {
        System.out.println("注解方式：添加图书");
        bookDao.save();
    }
}