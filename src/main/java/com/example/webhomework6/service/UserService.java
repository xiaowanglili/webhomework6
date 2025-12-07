package com.example.webhomework6.service;

import com.example.webhomework6.dao.UserDAO;
import com.example.webhomework6.pojo.User;
import com.example.webhomework6.util.PasswordUtil;

public class UserService {

    private final UserDAO userDAO = new UserDAO();

    public String register(String username, String password, String email) {
        if (username == null || username.isBlank() ||
                password == null || password.isBlank()) {
            return "用户名和密码不能为空";
        }
        if (userDAO.findByUsername(username) != null) {
            return "用户名已存在";
        }
        String hash = PasswordUtil.hashPassword(password);
        User u = new User();
        u.setUsername(username);
        u.setPasswordHash(hash);
        u.setEmail(email);
        boolean ok = userDAO.save(u);
        return ok ? null : "注册失败，请稍后再试";
    }

    public User login(String username, String password) {
        User u = userDAO.findByUsername(username);
        if (u == null) return null;
        String hash = PasswordUtil.hashPassword(password);
        if (hash.equals(u.getPasswordHash())) {
            return u;
        }
        return null;
    }
}
