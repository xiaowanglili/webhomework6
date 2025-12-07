<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>二手物品列表</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<!-- 顶部导航栏 -->
<div class="nav">
    <div class="nav-left">
        <span class="logo">webhomework6 二手平台</span>
    </div>
    <div class="nav-right">
        <c:choose>
            <c:when test="${not empty sessionScope.currentUser}">
                <span>欢迎，${sessionScope.currentUser.username}</span>

                <!-- ⭐ 修改：原“发布物品”按钮改为“我的物品” -->
                <a href="${pageContext.request.contextPath}/myitems" class="btn">我的物品</a>

                <a href="${pageContext.request.contextPath}/logout" class="btn btn-outline">退出</a>
            </c:when>
            <c:otherwise>
                <a href="${pageContext.request.contextPath}/login" class="btn">登录</a>
                <a href="${pageContext.request.contextPath}/register" class="btn btn-outline">注册</a>
            </c:otherwise>
        </c:choose>
    </div>
</div>

<!-- 搜索栏 -->
<div class="container">
    <form method="get" action="${pageContext.request.contextPath}/items" class="search-form">
        <input type="text" name="keyword" placeholder="搜索标题或描述"
               value="${keyword}">
        <button type="submit">搜索</button>
    </form>

    <c:if test="${empty items}">
        <p>暂无物品。</p>
    </c:if>

    <div class="item-list">

        <c:forEach var="item" items="${items}">
            <div class="item-card">

                <!-- 标题 -->
                <h3>${item.title}</h3>

                <!-- 价格 -->
                <p class="price">
                    <c:choose>
                        <c:when test="${item.price != null}">
                            ￥${item.price}
                        </c:when>
                        <c:otherwise>
                            价格面议
                        </c:otherwise>
                    </c:choose>
                </p>

                <!-- 描述 -->
                <p class="desc">${item.description}</p>

                <!-- ⭐ 操作按钮区域 -->
                <div class="item-actions">

                    <!-- ⭐ 如果用户已登录 且 当前物品的卖家不是该用户 → 显示购买按钮 -->
                    <c:if test="${not empty sessionScope.currentUser
                                and sessionScope.currentUser.id != item.sellerId}">
                        <form method="post" action="${pageContext.request.contextPath}/purchase" style="display:inline;">
                            <input type="hidden" name="id" value="${item.id}">
                            <input type="hidden" name="sellerId" value="${item.sellerId}">
                            <button type="submit" class="btn-sm btn-buy">购买</button>
                        </form>
                    </c:if>

                    <!-- ⭐ 如果未登录 → 不显示购买，让用户先登录 -->
                    <c:if test="${empty sessionScope.currentUser}">
                        <a href="${pageContext.request.contextPath}/login" class="btn-sm btn-buy">登录后购买</a>
                    </c:if>

                    <!-- ⭐ 不显示：编辑 / 删除（卖家管理只能在 myitems.jsp 进行） -->

                </div>

            </div>
        </c:forEach>
    </div>
</div>

</body>
</html>
