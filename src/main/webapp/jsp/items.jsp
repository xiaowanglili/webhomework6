<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>二手物品列表</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>

<h2>二手物品列表</h2>

<form action="../items" method="get" class="search-box">
    <input type="text" name="q" placeholder="搜索物品…" value="${keyword}">
    <button type="submit" class="btn">搜索</button>
</form>

<table>
    <tr>
        <th>标题</th>
        <th>描述</th>
        <th>价格</th>
    </tr>

    <c:forEach var="i" items="${items}">
        <tr>
            <td>${i.title}</td>
            <td>${i.description}</td>
            <td>${i.price}</td>
        </tr>
    </c:forEach>
</table>

<br>

<a class="btn" href="../myItems">我的发布</a>
<a class="btn" href="../item/add">发布物品</a>
<a class="btn" href="../index.jsp">返回首页</a>

</body>
</html>
