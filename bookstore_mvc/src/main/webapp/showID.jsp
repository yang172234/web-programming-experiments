<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>登录信息</title>
    <link href="css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container" style="max-width: 400px; margin-top: 100px;">
    <div class="panel panel-success">
        <div class="panel-heading">
            <h3 class="panel-title">登录信息</h3>
        </div>
        <div class="panel-body">
            <%
                String id = request.getParameter("id");
                String pwd = request.getParameter("pwd");
            %>
            <p><strong>用户名：</strong><%= id %></p>
            <p><strong>密码：</strong><%= pwd %></p>
            <a href="index.jsp" class="btn btn-primary">返回首页</a>
        </div>
    </div>
</div>
</body>
</html>