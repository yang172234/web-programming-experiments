package com.demo;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.util.Date;

public class ShowSession extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        // 获取HttpSession对象，参数true表示如果不存在则创建
        HttpSession session = request.getSession(true);

        String heading = null;

        // 从session中获取访问次数
        Integer accessCount = (Integer) session.getAttribute("accessCount");

        if (accessCount == null) {
            accessCount = new Integer(0);
            heading = "欢迎首次访问！";
        } else {
            heading = "欢迎回来！";
            accessCount = new Integer(accessCount.intValue() + 1);
        }

        // 将更新后的访问次数存回session
        session.setAttribute("accessCount", accessCount);

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Session跟踪示例</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; margin: 50px; background-color: #f0f0f0; }");
        out.println(".container { max-width: 600px; margin: 0 auto; padding: 20px; background-color: white; border-radius: 8px; }");
        out.println("h1 { color: #333; text-align: center; }");
        out.println("table { width: 100%; border-collapse: collapse; margin-top: 20px; }");
        out.println("th { background-color: #ffad00; padding: 10px; text-align: left; }");
        out.println("td { border: 1px solid #ddd; padding: 8px; }");
        out.println("tr:nth-child(even) { background-color: #f2f2f2; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h1>" + heading + "</h1>");
        out.println("<h2>您的Session信息</h2>");
        out.println("<table border='1'>");
        out.println("<tr><th>信息类型</th><th>值</th></tr>");
        out.println("<tr><td>Session ID</td><td>" + session.getId() + "</td></tr>");
        out.println("<tr><td>创建时间</td><td>" + new Date(session.getCreationTime()) + "</td></tr>");
        out.println("<tr><td>最后访问时间</td><td>" + new Date(session.getLastAccessedTime()) + "</td></tr>");
        out.println("<tr><td>访问次数</td><td>" + accessCount + "</td></tr>");
        out.println("<tr><td>会话超时时间</td><td>" + session.getMaxInactiveInterval() + " 秒</td></tr>");
        out.println("</table>");
        out.println("<p><a href='ShowSession'>刷新页面</a> | <a href='html/index.html'>返回首页</a></p>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");

        out.close();
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}