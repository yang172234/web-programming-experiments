package com.demo;

import com.demo.service.BookService;
import com.demo.service.CategoryService;
import com.demo.service.UserService;
import com.demo.vo.Book;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringTest {

    // 获取Spring容器
    private ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

    // 测试无参构造实例化
    @Test
    public void testNoArgConstructor() {
        BookService service = (BookService) context.getBean("bookService");
        service.addBook();
    }

    // 测试有参构造实例化
    @Test
    public void testHasArgConstructor() {
        BookService service = (BookService) context.getBean("bookServiceWithParam");
        service.addBook();
    }

    // 测试静态工厂实例化
    @Test
    public void testStaticFactory() {
        UserService userService = (UserService) context.getBean("userService");
        userService.addUser();
    }

    // 测试实例工厂实例化
    @Test
    public void testInstanceFactory() {
        CategoryService categoryService = (CategoryService) context.getBean("categoryService");
        categoryService.findAllCategory();
    }

    // 测试单例和多例作用域
    @Test
    public void testScope() {
        BookService s1 = (BookService) context.getBean("bookServiceSingleton");
        BookService s2 = (BookService) context.getBean("bookServiceSingleton");
        System.out.println("单例模式 - 是否同一个对象：" + (s1 == s2));
        System.out.println("s1.hashCode=" + s1.hashCode() + ", s2.hashCode=" + s2.hashCode());

        BookService p1 = (BookService) context.getBean("bookServicePrototype");
        BookService p2 = (BookService) context.getBean("bookServicePrototype");
        System.out.println("多例模式 - 是否同一个对象：" + (p1 == p2));
        System.out.println("p1.hashCode=" + p1.hashCode() + ", p2.hashCode=" + p2.hashCode());
    }

    // 测试属性注入（构造注入）
    @Test
    public void testConstructorInjection() {
        Book book = (Book) context.getBean("book1");
        book.show();
    }

    // 测试属性注入（Setter注入）
    @Test
    public void testSetterInjection() {
        Book book = (Book) context.getBean("book2");
        book.show();
    }

    // 测试依赖注入
    @Test
    public void testDependencyInjection() {
        BookService service = (BookService) context.getBean("bookServiceWithDI");
        service.addBook();
    }
}
