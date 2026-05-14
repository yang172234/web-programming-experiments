package com.demo;

import com.demo.service.BookServiceAnno;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringAnnotationTest {

    private ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

    @Test
    public void testAnnotation() {
        BookServiceAnno service = context.getBean(BookServiceAnno.class);
        service.addBook();
    }
}