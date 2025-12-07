<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>发布新物品</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>

<h2>发布新物品</h2>

<form action="../item/add" method="post" class="form-box">
    <label>标题：</label>
    <input name="title" required>

    <label>描述：</label>
    <input name="description">

    <label>价格：</label>
    <input name="price" required>

    <button type="submit" class="btn">提交</button>
</form>

<br>

<a class="btn" href="../myItems">返回我的发布</a>

</body>
</html>
