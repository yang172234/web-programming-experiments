package com.demo;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ContextDemoServlet extends HttpServlet {

    String email = null;
    String telephone = null;
    ServletContext context = null;

    public void init() {
        // 获取ServletContext对象
        context = getServletContext();

        // 获取应用范围的初始化参数
        email = context.getInitParameter("email");
        telephone = context.getInitParameter("telephone");

        // 将信息写入日志文件
        context.log("=== ContextDemoServlet 启动 ===");
        context.log("Email地址: " + email);
        context.log("电话: " + telephone);
        context.log("服务器信息: " + context.getServerInfo());
        context.log("Servlet版本: " + context.getMajorVersion() + "." + context.getMinorVersion());
    }

    public void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=gb2312");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>ServletContext演示</h2>");
        out.println("Email地址：" + email + "<br>");
        out.println("电话：" + telephone + "<br>");
        out.println("服务器信息：" + context.getServerInfo() + "<br>");
        out.println("Servlet版本：" + context.getMajorVersion() + "." + context.getMinorVersion() + "<br>");

        // 记录访问日志
        context.log("用户访问了ContextDemoServlet");

        out.println("</body></html>");
        out.close();
    }
}