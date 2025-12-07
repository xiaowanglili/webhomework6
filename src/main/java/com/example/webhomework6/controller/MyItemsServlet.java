package com.example.webhomework6.controller;

import com.example.webhomework6.pojo.User;
import com.example.webhomework6.service.ItemService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/myItems")
public class MyItemsServlet extends HttpServlet {

    private final ItemService service = new ItemService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        User u = (User) req.getSession().getAttribute("user");

        if (u == null) {
            resp.sendRedirect("login");
            return;
        }

        req.setAttribute("myItems", service.myItems(u.getId()));
        req.getRequestDispatcher("/jsp/my-items.jsp").forward(req, resp);
    }
}
