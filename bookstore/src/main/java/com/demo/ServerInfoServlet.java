package com.demo;

import java.io.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;

public class ServerInfoServlet extends GenericServlet {

    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=GB2312");
        PrintWriter out = response.getWriter();

        // 获取HttpServletRequest对象（用于获取服务器信息）
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        ServletContext sc = getServletContext();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>获取服务器端信息</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; margin: 20px; }");
        out.println("h2 { color: #333; }");
        out.println("table { border-collapse: collapse; width: 500px; }");
        out.println("td { border: 1px solid #ddd; padding: 8px; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");

        out.println("<h2>服务器端信息：</h2>");
        out.println("<table>");
        out.println("<tr><td width='40%'><strong>站点名</strong></td><td>" + httpRequest.getServerName() + "</td></tr>");
        out.println("<tr><td><strong>端口号</strong></td><td>" + httpRequest.getServerPort() + "</td></tr>");
        out.println("<tr><td><strong>服务器类型</strong></td><td>" + sc.getServerInfo() + "</td></tr>");
        out.println("<tr><td><strong>支持Servlet版本</strong></td><td>" + sc.getMajorVersion() + "." + sc.getMinorVersion() + "</td></tr>");
        out.println("<tr><td><strong>服务器属性</strong></td><td>");

        // 获得服务器属性集合
        Enumeration<String> attributes = sc.getAttributeNames();
        while (attributes.hasMoreElements()) {
            String name = attributes.nextElement();
            out.println(name + "<br>");
        }

        out.println("</td></tr>");
        out.println("</table>");
        out.println("</body>");
        out.println("</html>");
        out.close();
    }
}