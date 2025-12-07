# 二手交易平台系统（webhomework6）

## 一、系统结构设计

本系统采用 MVC 分层架构，结构清晰、易于维护，包含以下部分：

### 1. Controller（控制层）
- 负责处理用户请求、管理登录状态、页面跳转。
- 主要文件：
  - `AuthServlet`（登录 / 退出）
  - `ItemListServlet`（展示所有物品）
  - `MyItemsServlet`（我的物品页面）
  - `PurchaseServlet`（购买物品）
  - `ItemCreateServlet` / `ItemEditServlet` / `ItemDeleteServlet`

### 2. Service（业务层）
- 封装系统业务逻辑。
- 主要功能：
  - 用户登录验证
  - 发布、修改、删除物品
  - 搜索功能
  - 禁止购买自己发布的物品
- 文件示例：
  - `UserService`
  - `ItemService`

### 3. DAO（数据访问层）
- 负责所有 SQL 操作，通过 JDBC 操作 MySQL。
- 文件示例：
  - `UserDAO`：用户注册、登录查询
  - `ItemDAO`：物品增删改查操作
- 数据库连接由 `DBUtil` 管理。

### 4. POJO（实体类）
- 用于封装数据库记录。
- 文件包括：
  - `User`
  - `Item`

### 5. View（表现层）
- 采用 JSP + JSTL + EL（无 Java 代码）。
- 主要页面：
  - `login.jsp`
  - `register.jsp`
  - `items.jsp`
  - `myitems.jsp`
  - `item_form.jsp`
- 样式文件统一位于 `css/style.css`。

---

## 二、数据库结构说明

系统包含两张核心表：`users` 和 `items`。

### 1. users 表（用户信息）

| 字段 | 类型 | 说明 |
|------|-------|--------|
| id | int | 主键，自增 |
| username | varchar(50) | 用户名，唯一 |
| password | varchar(100) | 加密存储的密码 |
| created_at | datetime | 注册时间（自动生成） |

示例 SQL：

```sql
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);
```

---

### 2. items 表（物品信息）

| 字段 | 类型 | 说明 |
|------|--------|---------|
| id | int | 主键，自增 |
| title | varchar(200) | 物品标题 |
| description | text | 物品描述 |
| price | decimal(10,2) | 价格 |
| seller_id | int | 发布者用户ID |
| created_at | datetime | 发布时间 |

示例 SQL：

```sql
CREATE TABLE items (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    seller_id INT NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (seller_id) REFERENCES users(id)
);
```

---

## 三、使用方法

### 1. 访问系统

---

http://10.100.164.34:8080/homework_6-1.0-SNAPSHOT/

---

### 2. 用户登录与注册

- 未登录用户必须先进入 `/login` 页面。
- 输入用户名与密码后可登录。
- 注册页面 `/register` 可创建新账号。
- 登录状态通过 Session 管理。

---

### 3. 发布物品

登录后点击“我的物品” → “发布新物品”  
填写标题、描述、价格后提交即可。

---

### 4. 浏览、搜索物品

在首页 `/items` 可查看所有物品。  
搜索框支持按标题 + 描述的模糊匹配查询。

---

### 5. 购买物品

- 点击“购买”按钮即可购买物品。
- 系统会自动：
  - 检查是否试图购买自己的物品（禁止）
  - 删除所购买的物品记录
  - 返回物品列表页面

---

### 6. 管理已发布的物品

进入 `/myitems` 可：

- 查看自己所有发布的物品  
- 修改物品  
- 删除物品  

---

## 四、测试账号

| 用户名 | 密码 |
|--------|------|
| **wrh** | **123456** |
| **wrh1** | **123456** |

两个账号均可正常：

- 登录系统  
- 发布物品  
- 搜索物品  
- 互相购买对方发布的物品（不会购买自己发布的物品）  

---