package com.demo;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class SecondServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // 获取ServletContext对象
        ServletContext context = getServletContext();

        // 从ServletContext中取出Student对象
        Student student = (Student) context.getAttribute("student");

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>学生信息显示</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; margin: 50px; background-color: #f0f0f0; }");
        out.println(".container { max-width: 400px; margin: 0 auto; padding: 20px; background-color: white; border-radius: 8px; }");
        out.println("h2 { text-align: center; }");
        out.println(".info { background-color: #e8f4f8; padding: 15px; border-radius: 4px; margin: 20px 0; }");
        out.println(".link { text-align: center; }");
        out.println("a { color: #4CAF50; text-decoration: none; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h2>学生信息</h2>");

        if (student != null) {
            out.println("<div class='info'>");
            out.println("<p><strong>学号：</strong>" + student.getSno() + "</p>");
            out.println("<p><strong>姓名：</strong>" + student.getName() + "</p>");
            out.println("</div>");
        } else {
            out.println("<div class='info'>");
            out.println("<p>没有找到学生信息！</p>");
            out.println("</div>");
        }

        out.println("<div class='link'>");
        out.println("<a href='../html/input.html'>← 返回录入页面</a>");
        out.println("</div>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");

        out.close();

        context.log("SecondServlet已处理，学生信息已显示");
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}