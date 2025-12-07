package com.example.webhomework6.controller;

import com.example.webhomework6.service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private final UserService service = new UserService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.getRequestDispatcher("/jsp/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        boolean ok = service.register(
                req.getParameter("username"),
                req.getParameter("password"),
                req.getParameter("email")
        );

        if (!ok) {
            req.setAttribute("error", "用户名已存在！");
            req.getRequestDispatcher("/jsp/register.jsp").forward(req, resp);
            return;
        }

        resp.sendRedirect("login");
    }
}

