package com.example.webhomework6.service;

import com.example.webhomework6.dao.ItemDao;
import com.example.webhomework6.pojo.Item;

import java.math.BigDecimal;
import java.util.List;

public class ItemService {

    private final ItemDao dao = new ItemDao();

    public List<Item> list(String keyword) {
        return dao.findAll(keyword);
    }

    public List<Item> myItems(int userId) {
        return dao.findBySeller(userId);
    }

    public boolean add(String title, String desc, BigDecimal price, int sellerId) {
        Item item = new Item();
        item.setTitle(title);
        item.setDescription(desc);
        item.setPrice(price);
        item.setSellerId(sellerId);
        return dao.insert(item);
    }

    public boolean delete(int id, int sellerId) {
        return dao.delete(id, sellerId);
    }
}
