<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>我的物品</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<h2>我发布的二手物品</h2>

<a href="${pageContext.request.contextPath}/items/create" class="btn">发布新物品</a>

<div class="items-container">

    <c:forEach items="${myitems}" var="item">
        <div class="item-card">
            <h3>${item.title}</h3>
            <p>${item.description}</p>
            <p>￥${item.price}</p>

            <!-- 编辑 -->
            <a href="${pageContext.request.contextPath}/items/edit?id=${item.id}" class="btn-edit">编辑</a>

            <!-- 删除 -->
            <a href="${pageContext.request.contextPath}/items/delete?id=${item.id}"
               onclick="return confirm('确认删除该物品吗？');"
               class="btn-delete">删除</a>
        </div>
    </c:forEach>

</div>

</body>
</html>
