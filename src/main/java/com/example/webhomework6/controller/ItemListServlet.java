package com.example.webhomework6.controller;

import com.example.webhomework6.service.ItemService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/items")
public class ItemListServlet extends HttpServlet {

    private final ItemService service = new ItemService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String q = req.getParameter("q");

        req.setAttribute("items", service.list(q));
        req.setAttribute("keyword", q);

        req.getRequestDispatcher("/jsp/items.jsp").forward(req, resp);
    }
}
