<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
    <title>注册</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>

<h2>注册</h2>

<c:if test="${not empty error}">
    <p class="error">${error}</p>
</c:if>

<form action="../register" method="post" class="form-box">
    <label>用户名：</label>
    <input name="username" required>

    <label>密码：</label>
    <input type="password" name="password" required>

    <label>邮箱：</label>
    <input name="email">

    <button type="submit" class="btn">注册</button>
</form>

</body>
</html>
