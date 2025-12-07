package com.example.webhomework6.controller;

import com.example.webhomework6.pojo.User;
import com.example.webhomework6.service.ItemService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/items/create")
public class ItemCreateServlet extends HttpServlet {

    private final ItemService itemService = new ItemService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // 复用 item_form.jsp
        req.setAttribute("action", "create");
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

        String title = req.getParameter("title");
        String description = req.getParameter("description");
        String price = req.getParameter("price");

        boolean ok = itemService.createItem(title, description, price, user.getId());
        if (!ok) {
            req.setAttribute("error", "发布失败，请检查价格格式或标题是否为空");
            req.setAttribute("action", "create");
            req.getRequestDispatcher("/jsp/item_form.jsp").forward(req, resp);
        } else {
            resp.sendRedirect(req.getContextPath() + "/items");
        }
    }
}
