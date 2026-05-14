package com.demo;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class GetCookie extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        String cookieName = "user";
        String cookieValue = null;

        // 获取客户端发送的所有Cookie
        Cookie[] cookies = request.getCookies();

        // 遍历查找指定名称的Cookie
        if (cookies != null) {
            for (int i = 0; i < cookies.length; i++) {
                Cookie cookie = cookies[i];
                if (cookie.getName().equals(cookieName)) {
                    cookieValue = cookie.getValue();
                    break;
                }
            }
        }

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>读取Cookie</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; margin: 50px; background-color: #f0f0f0; }");
        out.println(".container { max-width: 500px; margin: 0 auto; padding: 20px; background-color: white; border-radius: 8px; }");
        out.println("h2 { color: #333; }");
        out.println(".success { color: #4CAF50; }");
        out.println(".error { color: #f44336; }");
        out.println("table { width: 100%; border-collapse: collapse; margin: 15px 0; }");
        out.println("td { border: 1px solid #ddd; padding: 8px; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h2>从浏览器读取Cookie</h2>");

        out.println("<table>");
        out.println("<tr><td><strong>Cookie名称</strong></td><td>" + cookieName + "</td></tr>");

        if (cookieValue != null) {
            out.println("<tr><td><strong>Cookie值</strong></td><td class='success'>" + cookieValue + "</td></tr>");
            out.println("</table>");
            out.println("<p class='success'>✓ 成功读取到Cookie！</p>");
        } else {
            out.println("<tr><td><strong>Cookie值</strong></td><td class='error'>未找到</td></tr>");
            out.println("</table>");
            out.println("<p class='error'>✗ 未找到名称为 '" + cookieName + "' 的Cookie。</p>");
            out.println("<p>请先访问 <a href='SendCookie'>SendCookie</a> 设置Cookie。</p>");
        }

        out.println("<hr>");
        out.println("<p><a href='SendCookie'>发送Cookie</a> | <a href='html/index.html'>返回首页</a></p>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");

        out.close();
    }
}