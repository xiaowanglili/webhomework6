package com.example.webhomework6.controller;

import com.example.webhomework6.pojo.User;
import com.example.webhomework6.service.ItemService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/item/add")
public class AddItemServlet extends HttpServlet {

    private final ItemService service = new ItemService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.getRequestDispatcher("/jsp/add-item.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        User u = (User) req.getSession().getAttribute("user");
        if (u == null) {
            resp.sendRedirect("../login");
            return;
        }

        service.add(
                req.getParameter("title"),
                req.getParameter("description"),
                new BigDecimal(req.getParameter("price")),
                u.getId()
        );

        resp.sendRedirect("../myItems");
    }
}
