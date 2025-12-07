package com.example.webhomework6.controller;

import com.example.webhomework6.pojo.User;
import com.example.webhomework6.service.ItemService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/purchase")
public class PurchaseServlet extends HttpServlet {

    private ItemService itemService = new ItemService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        User user = (User) session.getAttribute("currentUser");

        if (user == null) {
            resp.sendRedirect("login");
            return;
        }

        int itemId = Integer.parseInt(req.getParameter("id"));
        int sellerId = Integer.parseInt(req.getParameter("sellerId"));

        // ❗ 不允许购买自己的物品
        if (user.getId() == sellerId) {
            resp.sendRedirect("items?error=self");
            return;
        }

        // ❗ 从数据库删除该物品
        itemService.deleteItem(itemId, sellerId);

        resp.sendRedirect("items?success=purchased");
    }
}
