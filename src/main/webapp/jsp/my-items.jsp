<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
    <title>我的发布</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>

<h2>我发布的物品</h2>

<table>
    <tr>
        <th>标题</th>
        <th>描述</th>
        <th>价格</th>
        <th>操作</th>
    </tr>

    <c:forEach var="i" items="${myItems}">
        <tr>
            <td>${i.title}</td>
            <td>${i.description}</td>
            <td>${i.price}</td>
            <td>
                <form action="../item/delete" method="post">
                    <input type="hidden" name="id" value="${i.id}">
                    <button class="btn-danger" type="submit">删除</button>
                </form>
            </td>
        </tr>
    </c:forEach>

</table>

<br>

<a class="btn" href="../item/add">发布新物品</a>
<a class="btn" href="../items">返回物品列表</a>

</body>
</html>
