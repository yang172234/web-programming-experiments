package com.demo;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class SendCookie extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        // 创建Cookie对象
        Cookie userCookie = new Cookie("user", "uid1234");

        // 设置Cookie有效期：7天（单位：秒）
        userCookie.setMaxAge(60 * 60 * 24 * 7);

        // 设置Cookie路径（可选，默认当前目录）
        userCookie.setPath("/");

        // 将Cookie添加到响应中发送给客户端
        response.addCookie(userCookie);

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>发送Cookie</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; margin: 50px; background-color: #f0f0f0; }");
        out.println(".container { max-width: 500px; margin: 0 auto; padding: 20px; background-color: white; border-radius: 8px; }");
        out.println("h2 { color: #4CAF50; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h2>✓ Cookie已发送到浏览器</h2>");
        out.println("<p><strong>Cookie名称：</strong>user</p>");
        out.println("<p><strong>Cookie值：</strong>uid1234</p>");
        out.println("<p><strong>有效期：</strong>7天</p>");
        out.println("<hr>");
        out.println("<p><a href='GetCookie'>读取Cookie</a> | <a href='html/index.html'>返回首页</a></p>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");

        out.close();
    }
}