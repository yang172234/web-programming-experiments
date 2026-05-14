package com.demo.factory;

import com.demo.service.CategoryService;
import com.demo.service.UserService;

public class BeanFactory {

    // 静态工厂方法
    public static UserService getUserService() {
        System.out.println("静态工厂创建UserService");
        return new UserService();
    }

    // 实例工厂方法
    public CategoryService getCategoryService() {
        System.out.println("实例工厂创建CategoryService"
        );
        return new CategoryService();
    }
}