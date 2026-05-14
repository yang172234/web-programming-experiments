<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.sql.*" %>
<%
    // 获取分类ID参数
    String categoryID = request.getParameter("id");

    if (categoryID != null && !categoryID.isEmpty()) {
        Class.forName("org.sqlite.JDBC");
        // 请修改为你的数据库路径
        String url = "jdbc:sqlite:D:/dropbox/bookstore.db";
        String sql = "select id, name, author, price, image, description, category_id from book where category_id = ?";

        Connection conn = DriverManager.getConnection(url);
        PreparedStatement pstat = conn.prepareStatement(sql);
        pstat.setString(1, categoryID);
        ResultSet rs = pstat.executeQuery();
%>
<div class="row">
    <%
        boolean hasBook = false;
        while (rs.next()) {
            hasBook = true;
    %>
    <div class="col-sm-6 col-md-4 book-item">
        <div class="thumbnail">
            <img src="images/book.jpg" alt="<%= rs.getString("name") %>">
            <div class="caption">
                <h4><%= rs.getString("name") %></h4>
                <p><strong>作者：</strong><%= rs.getString("author") %></p>
                <p><strong>价格：</strong>¥<%= rs.getDouble("price") %></p>
                <p><%= rs.getString("description") %></p>
                <p>
                    <a href="#" class="btn btn-primary" role="button">加入购物车</a>
                    <a href="#" class="btn btn-default" role="button">查看详情</a>
                </p>
            </div>
        </div>
    </div>
    <%
        }
        if (!hasBook) {
    %>
    <div class="col-md-12">
        <div class="alert alert-warning">该分类下暂无书籍</div>
    </div>
    <%
        }
        pstat.close();
        conn.close();
    %>
</div>
<%
} else {
%>
<div class="row">
    <div class="col-md-12">
        <div class="alert alert-danger">参数错误</div>
    </div>
</div>
<%
    }
%>