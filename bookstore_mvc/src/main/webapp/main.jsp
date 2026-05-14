<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>网上书店</title>
    <link href="css/bootstrap.min.css" rel="stylesheet"/>
    <style>
        body { background-color: #f5f5f5; }
        .header { background-color: #fff; padding: 20px 0; border-bottom: 1px solid #ddd; margin-bottom: 20px; }
        .login h1 { margin: 0; font-size: 24px; }
        .red { color: #ff0000; }
        .links { text-align: right; padding-top: 10px; }
        .thumbnail { height: 350px; margin-bottom: 20px; }
        .thumbnail img { height: 180px; width: 100%; object-fit: cover; }
        .nav-list { background-color: #fff; border-radius: 5px; padding: 10px; }
        .nav-header { font-weight: bold; font-size: 16px; }
    </style>
</head>
<body onload="initAJAX(); showCategory()">

<div class="header">
    <div class="container">
        <div class="row">
            <div class="login col-md-4">
                <h1><a href="#">欢迎来到<strong>我的</strong>书店</a><span class="red">.</span></h1>
            </div>
            <div class="links col-md-8">
                <a href="#" data-toggle="modal" data-target="#myModal">登录</a>
                <a href="#">注册</a>
            </div>
        </div>
    </div>
</div>

<!-- 登录弹窗 -->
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

<div class="container">
    <div class="row">
        <!-- 左侧分类 -->
        <div class="col-md-3">
            <ul class="nav nav-list" id="categorylist">
                <li class="nav-header">书籍类型</li>
            </ul>
        </div>
        <!-- 右侧书籍 -->
        <div class="col-md-9" id="book">
            <div class="alert alert-info">请点击左侧分类查看书籍</div>
        </div>
    </div>
</div>

<script src="js/jquery.min.js"></script>
<script src="js/bootstrap.min.js"></script>
<script src="js/commons.js"></script>

<script>
    function showCategory() {
        xmlHttp.open("GET", "/bookstore_mvc/category", true);
        xmlHttp.onreadystatechange = function() {
            if (xmlHttp.readyState == 4 && xmlHttp.status == 200) {
                var data = JSON.parse(xmlHttp.responseText);
                var html = '<li class="nav-header">书籍类型</li>';
                for (var i in data) {
                    html += '<li><a href="javascript:showBook(' + data[i].id + ')">' + data[i].name + '</a></li>';
                }
                document.getElementById("categorylist").innerHTML = html;
            }
        };
        xmlHttp.send();
    }

    function showBook(categoryId) {
        xmlHttp.open("GET", "/bookstore_mvc/getBookByCategoryId?id=" + categoryId, true);
        xmlHttp.onreadystatechange = function() {
            if (xmlHttp.readyState == 4 && xmlHttp.status == 200) {
                var data = JSON.parse(xmlHttp.responseText);
                var html = '<div class="row">';
                for (var i in data) {
                    var desc = data[i].description || '';
                    if (desc.length > 20) desc = desc.substring(0, 17) + '...';
                    html += '<div class="col-sm-6 col-md-4">' +
                        '<div class="thumbnail">' +
                        '<img src="images/book.jpg" alt="' + data[i].name + '">' +
                        '<div class="caption">' +
                        '<h4>' + data[i].name + '</h4>' +
                        '<p>作者：' + (data[i].author || '未知') + '</p>' +
                        '<p>价格：¥' + data[i].price + '</p>' +
                        '<p>' + desc + '</p>' +
                        '<p><a href="#" class="btn btn-primary">加入购物车</a></p>' +
                        '</div></div></div>';
                }
                html += '</div>';
                if (data.length == 0) html = '<div class="alert alert-warning">暂无书籍</div>';
                document.getElementById("book").innerHTML = html;
            }
        };
        xmlHttp.send();
    }
</script>

</body>
</html>