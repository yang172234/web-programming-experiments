<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html>
<head>
    <link href="css/bootstrap.min.css" rel="stylesheet"/>
    <link href="css/style.css" rel="stylesheet"/>
    <title>网上书店</title>
    <style>
        body { background-color: #f5f5f5; }
        .header { background-color: #fff; padding: 20px 0; border-bottom: 1px solid #ddd; margin-bottom: 20px; }
        .login h1 { margin: 0; font-size: 24px; }
        .login a { color: #333; text-decoration: none; }
        .login a:hover { text-decoration: none; }
        .red { color: #ff0000; font-size: 30px; }
        .links { text-align: right; padding-top: 10px; }
        .links a { margin-left: 15px; }
        .nav-list { background-color: #fff; border-radius: 5px; padding: 10px; }
        .nav-header { font-weight: bold; font-size: 16px; }
        .book-item { margin-bottom: 20px; }
        .thumbnail { height: 380px; }
        .thumbnail img { height: 200px; width: 100%; object-fit: cover; }
    </style>
</head>
<body onload="initAJAX()">
<!-- 头部区域 -->
<div class="header">
    <div class="container">
        <div class="row">
            <div class="login col-md-4">
                <h1>
                    <a href="#">欢迎来到<strong>我的</strong>书店</a>
                    <span class="red">.</span>
                </h1>
            </div>
            <div class="links col-md-8">
                <a class="login" href="#" data-toggle="modal" data-target="#myModal">登录</a>
                <a class="register" href="#">注册</a>
            </div>
        </div>
    </div>
</div>

<!-- 模态窗口（登录弹窗） -->
<div class="modal fade" id="myModal">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <button type="button" class="close" data-dismiss="modal">&times;</button>
                <h4 class="modal-title">用户登录</h4>
            </div>
            <div class="modal-body">
                <form action="showID.jsp" method="post">
                    <div class="form-group">
                        <label>用户名</label>
                        <input name="id" class="form-control" type="text" placeholder="请输入用户名">
                    </div>
                    <div class="form-group">
                        <label>密码</label>
                        <input name="pwd" class="form-control" type="password" placeholder="请输入密码">
                    </div>
                    <div class="text-right">
                        <button class="btn btn-primary" type="submit">登录</button>
                        <button class="btn btn-danger" data-dismiss="modal">取消</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>

<!-- 下方左右区域 -->
<div class="container">
    <div class="row">
        <!-- 左侧：书籍分类 -->
        <div class="col-md-3">
            <ul class="nav nav-list">
                <li class="nav-header">书籍类型</li>
                <%
                    // JDBC查询分类数据
                    Class.forName("org.sqlite.JDBC");
                    // 请修改为你的数据库路径
                    String url = "jdbc:sqlite:D:/dropbox/bookstore.db";
                    String sql = "select id, name, description from category";
                    Connection conn = DriverManager.getConnection(url);
                    Statement stat = conn.createStatement();
                    ResultSet rs = stat.executeQuery(sql);

                    while (rs.next()) {
                %>
                <li>
                    <a href="#" onclick="showBook(<%=rs.getString("id")%>)">
                        <%=rs.getString("name")%>
                    </a>
                </li>
                <%
                    }
                    stat.close();
                    conn.close();
                %>
            </ul>
        </div>

        <!-- 右侧：书籍信息 -->
        <div class="col-md-9" id="book">
            <div class="row">
                <div class="alert alert-info">
                    <strong>提示：</strong> 请点击左侧分类查看书籍信息
                </div>
            </div>
        </div>
    </div>
</div>

<script src="js/jquery.min.js"></script>
<script src="js/bootstrap.min.js"></script>
<script src="js/commons.js"></script>

<script language="JavaScript">
    function showBook(categoryID) {
        xmlHttp.onreadystatechange = function() {
            if (xmlHttp.readyState == 4) {
                if (xmlHttp.status == 200) {
                    var data = xmlHttp.responseText;
                    document.getElementById("book").innerHTML = data;
                }
            }
        }
        xmlHttp.open("GET", "getBook.jsp?id=" + categoryID, true);
        xmlHttp.send();
    }
</script>
</body>
</html>