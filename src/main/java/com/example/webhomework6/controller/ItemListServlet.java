package com.example.webhomework6.controller;

import com.example.webhomework6.pojo.Item;
import com.example.webhomework6.service.ItemService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/items")
public class ItemListServlet extends HttpServlet {

    private final ItemService itemService = new ItemService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String keyword = req.getParameter("keyword");
        List<Item> items = itemService.listItems(keyword);
        req.setAttribute("items", items);
        req.setAttribute("keyword", keyword);
        req.getRequestDispatcher("/jsp/items.jsp").forward(req, resp);
    }
}
