package com.demo;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class FirstServlet extends HttpServlet {

    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 设置请求编码
        request.setCharacterEncoding("UTF-8");

        // 获取表单参数
        String sno = request.getParameter("sno");
        String name = request.getParameter("name");

        // 创建Student对象
        Student student = new Student(sno, name);

        // 获取ServletContext对象
        ServletContext context = getServletContext();

        // 将Student对象存储到ServletContext中
        context.setAttribute("student", student);

        // 记录日志
        context.log("学生信息已存储：学号=" + sno + "，姓名=" + name);

        // 获取RequestDispatcher对象并转发请求
        RequestDispatcher dispatcher = context.getRequestDispatcher("/secondServlet");
        dispatcher.forward(request, response);
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("html/input.html");
    }
}