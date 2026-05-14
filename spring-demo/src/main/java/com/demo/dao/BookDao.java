package com.demo.dao;

import org.springframework.stereotype.Repository;

@Repository
public class BookDao {

    public void save() {
        System.out.println("BookDao：保存图书到数据库");
    }
}