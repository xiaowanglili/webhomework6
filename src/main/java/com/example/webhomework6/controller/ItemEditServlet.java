package com.example.webhomework6.controller;

import com.example.webhomework6.pojo.Item;
import com.example.webhomework6.pojo.User;
import com.example.webhomework6.service.ItemService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/items/edit")
public class ItemEditServlet extends HttpServlet {

    private final ItemService itemService = new ItemService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        User user = (User) req.getSession().getAttribute("currentUser");
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        int id = Integer.parseInt(req.getParameter("id"));
        Item item = itemService.getItem(id);
        if (item == null || item.getSellerId() != user.getId()) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "无权编辑该物品");
            return;
        }

        req.setAttribute("item", item);
        req.setAttribute("action", "edit");
        req.getRequestDispatcher("/jsp/item_form.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        User user = (User) req.getSession().getAttribute("currentUser");
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        int id = Integer.parseInt(req.getParameter("id"));
        String title = req.getParameter("title");
        String description = req.getParameter("description");
        String price = req.getParameter("price");

        boolean ok = itemService.updateItem(id, title, description, price, user.getId());
        if (!ok) {
            req.setAttribute("error", "更新失败，请检查");
            Item item = itemService.getItem(id);
            req.setAttribute("item", item);
            req.setAttribute("action", "edit");
            req.getRequestDispatcher("/jsp/item_form.jsp").forward(req, resp);
        } else {
            resp.sendRedirect(req.getContextPath() + "/items");
        }
    }
}
