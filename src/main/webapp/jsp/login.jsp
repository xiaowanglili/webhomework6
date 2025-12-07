<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
    <title>登录</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<h2>登录</h2>

<c:if test="${not empty error}">
    <p class="error">${error}</p>
</c:if>

<form action="../login" method="post" class="form-box">
    <label>用户名：</label>
    <input name="username" required>

    <label>密码：</label>
    <input type="password" name="password" required>

    <button type="submit" class="btn">登录</button>
</form>

<br>

<!-- 🔥 新增注册按钮 -->
<a class="btn" href="../register">没有账号？点击注册</a>

</body>
</html>
