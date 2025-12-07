package com.example.webhomework6.service;

import com.example.webhomework6.dao.ItemDAO;
import com.example.webhomework6.pojo.Item;

import java.math.BigDecimal;
import java.util.List;

public class ItemService {

    private final ItemDAO itemDAO = new ItemDAO();

    public List<Item> listItems(String keyword) {
        return itemDAO.findAll(keyword);
    }

    public Item getItem(int id) {
        return itemDAO.findById(id);
    }

    public boolean createItem(String title, String desc, String priceStr, int sellerId) {
        if (title == null || title.isBlank()) return false;
        BigDecimal price = null;
        try {
            if (priceStr != null && !priceStr.isBlank()) {
                price = new BigDecimal(priceStr);
            }
        } catch (NumberFormatException e) {
            return false;
        }
        Item item = new Item();
        item.setTitle(title);
        item.setDescription(desc);
        item.setPrice(price);
        item.setSellerId(sellerId);
        return itemDAO.save(item);
    }

    public boolean updateItem(int id, String title, String desc, String priceStr, int sellerId) {
        BigDecimal price = null;
        try {
            if (priceStr != null && !priceStr.isBlank()) {
                price = new BigDecimal(priceStr);
            }
        } catch (NumberFormatException e) {
            return false;
        }
        Item item = new Item();
        item.setId(id);
        item.setTitle(title);
        item.setDescription(desc);
        item.setPrice(price);
        item.setSellerId(sellerId);
        return itemDAO.update(item);
    }

    public boolean deleteItem(int id, int sellerId) {
        return itemDAO.delete(id, sellerId);
    }

    public List<Item> findBySellerId(int sellerId) {
        return itemDAO.findBySellerId(sellerId);
    }

}
