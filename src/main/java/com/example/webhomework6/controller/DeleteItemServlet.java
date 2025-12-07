package com.example.webhomework6.controller;

import com.example.webhomework6.pojo.User;
import com.example.webhomework6.service.ItemService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/item/delete")
public class DeleteItemServlet extends HttpServlet {

    private final ItemService service = new ItemService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        User u = (User) req.getSession().getAttribute("user");

        if (u == null) {
            resp.sendRedirect("../login");
            return;
        }

        int id = Integer.parseInt(req.getParameter("id"));
        service.delete(id, u.getId());

        resp.sendRedirect("../myItems");
    }
}

