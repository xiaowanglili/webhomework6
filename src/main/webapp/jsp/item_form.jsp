<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>
        <c:choose>
            <c:when test="${action == 'edit'}">编辑物品</c:when>
            <c:otherwise>发布物品</c:otherwise>
        </c:choose>
    </title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <h2>
        <c:choose>
            <c:when test="${action == 'edit'}">编辑物品</c:when>
            <c:otherwise>发布物品</c:otherwise>
        </c:choose>
    </h2>

    <c:if test="${not empty error}">
        <div class="alert alert-error">${error}</div>
    </c:if>

    <form method="post"
          action="<c:choose>
                    <c:when test='${action == "edit"}'>
                        ${pageContext.request.contextPath}/items/edit
                    </c:when>
                    <c:otherwise>
                        ${pageContext.request.contextPath}/items/create
                    </c:otherwise>
                  </c:choose>">

        <c:if test="${action == 'edit'}">
            <input type="hidden" name="id" value="${item.id}">
        </c:if>

        <label>标题：</label>
        <input type="text" name="title"
               value="<c:out value='${item.title}'/>" required>

        <label>价格（可选）：</label>
        <input type="text" name="price"
               value="<c:out value='${item.price}'/>">

        <label>描述：</label>
        <textarea name="description" rows="4"><c:out value='${item.description}'/></textarea>

        <button type="submit">
            <c:choose>
                <c:when test="${action == 'edit'}">保存修改</c:when>
                <c:otherwise>发布</c:otherwise>
            </c:choose>
        </button>

        <a href="${pageContext.request.contextPath}/items" class="btn-outline">返回列表</a>
    </form>
</div>
</body>
</html>
