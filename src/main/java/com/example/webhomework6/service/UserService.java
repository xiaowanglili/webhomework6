package com.example.webhomework6.service;

import com.example.webhomework6.dao.UserDao;
import com.example.webhomework6.pojo.User;
import com.example.webhomework6.util.PasswordUtil;

public class UserService {

    private final UserDao dao = new UserDao();

    public boolean register(String username, String password, String email) {
        if (dao.findByUsername(username) != null)
            return false;

        User u = new User();
        u.setUsername(username);
        u.setPasswordHash(PasswordUtil.hash(password));
        u.setEmail(email);

        return dao.insert(u);
    }

    public User login(String username, String password) {
        User u = dao.findByUsername(username);
        if (u == null)
            return null;

        return PasswordUtil.hash(password).equals(u.getPasswordHash()) ? u : null;
    }
}

