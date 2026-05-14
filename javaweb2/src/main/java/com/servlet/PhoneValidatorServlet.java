package com.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.regex.Pattern;

/**
 * 电话号码验证Servlet
 * 功能：验证用户提交的电话号码格式是否正确
 */
public class PhoneValidatorServlet extends HttpServlet {

    // 电话号码格式正则表达式：ddd-dddd-dddd
    private static final String PHONE_PATTERN = "^\\d{3}-\\d{4}-\\d{4}$";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 处理GET请求，重定向到表单页面
        response.sendRedirect("phoneForm.html");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 设置请求编码，解决中文乱码问题
        request.setCharacterEncoding("UTF-8");

        // 获取表单提交的数据
        String username = request.getParameter("username");
        String phone = request.getParameter("phone");

        // 验证电话号码格式
        boolean isValid = validatePhoneNumber(phone);

        // 设置响应内容类型和编码
        response.setContentType("text/html;charset=UTF-8");

        // 获取输出流
        PrintWriter out = response.getWriter();

        // 生成HTML响应页面
        out.println("<!DOCTYPE html>");
        out.println("<html lang='zh-CN'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>验证结果</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; margin: 50px; background-color: #f5f5f5; }");
        out.println(".container { max-width: 500px; margin: 0 auto; padding: 20px; background-color: white; ");
        out.println("border-radius: 8px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }");
        out.println("h2 { text-align: center; }");
        out.println(".success { color: #4CAF50; background-color: #dff0d8; padding: 15px; border-radius: 4px; }");
        out.println(".error { color: #f44336; background-color: #f2dede; padding: 15px; border-radius: 4px; }");
        out.println(".info { margin-top: 20px; padding: 10px; background-color: #f0f0f0; border-radius: 4px; }");
        out.println(".back-link { display: inline-block; margin-top: 20px; text-decoration: none; color: #4CAF50; }");
        out.println(".back-link:hover { text-decoration: underline; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h2>电话号码验证结果</h2>");

        // 显示用户信息
        out.println("<div class='info'>");
        out.println("<p><strong>用户名：</strong>" + username + "</p>");
        out.println("<p><strong>提交的电话号码：</strong>" + phone + "</p>");
        out.println("</div>");

        // 显示验证结果
        if (isValid) {
            out.println("<div class='success'>");
            out.println("<p>✓ 验证通过！</p>");
            out.println("<p>电话号码格式正确，符合 ddd-dddd-dddd 格式要求。</p>");
            out.println("</div>");
        } else {
            out.println("<div class='error'>");
            out.println("<p>✗ 验证失败！</p>");
            out.println("<p>电话号码格式错误！正确格式应为：ddd-dddd-dddd（如：123-4567-8901）</p>");
            out.println("<p>要求：<br>");
            out.println("- 前3位必须为数字<br>");
            out.println("- 中间4位必须为数字<br>");
            out.println("- 最后4位必须为数字<br>");
            out.println("- 使用短横线(-)分隔</p>");
            out.println("</div>");
        }

        out.println("<a href='phoneForm.html' class='back-link'>← 返回表单页面</a>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");

        out.close();
    }

    /**
     * 验证电话号码格式
     * @param phone 电话号码字符串
     * @return true-格式正确，false-格式错误
     */
    private boolean validatePhoneNumber(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        // 使用正则表达式验证格式
        return Pattern.matches(PHONE_PATTERN, phone);
    }
}