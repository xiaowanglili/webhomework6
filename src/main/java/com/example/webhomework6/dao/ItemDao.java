package com.example.webhomework6.dao;

import com.example.webhomework6.pojo.Item;
import com.example.webhomework6.util.DBUtil;

import java.sql.*;
import java.util.*;

public class ItemDao {

    public List<Item> findAll(String keyword) {
        List<Item> list = new ArrayList<>();
        boolean search = keyword != null && !keyword.isBlank();

        String sql = search ?
                "SELECT * FROM items WHERE title LIKE ? OR description LIKE ? ORDER BY created_at DESC"
                :
                "SELECT * FROM items ORDER BY created_at DESC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            if (search) {
                String p = "%" + keyword + "%";
                ps.setString(1, p);
                ps.setString(2, p);
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Item i = new Item();
                i.setId(rs.getInt("id"));
                i.setTitle(rs.getString("title"));
                i.setDescription(rs.getString("description"));
                i.setPrice(rs.getBigDecimal("price"));
                i.setSellerId(rs.getInt("seller_id"));
                list.add(i);
            }

        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public List<Item> findBySeller(int sellerId) {
        List<Item> list = new ArrayList<>();
        String sql = "SELECT * FROM items WHERE seller_id=? ORDER BY created_at DESC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, sellerId);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Item i = new Item();
                i.setId(rs.getInt("id"));
                i.setTitle(rs.getString("title"));
                i.setDescription(rs.getString("description"));
                i.setPrice(rs.getBigDecimal("price"));
                i.setSellerId(rs.getInt("seller_id"));
                list.add(i);
            }

        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public boolean insert(Item item) {
        String sql = "INSERT INTO items(title,description,price,seller_id) VALUES(?,?,?,?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, item.getTitle());
            ps.setString(2, item.getDescription());
            ps.setBigDecimal(3, item.getPrice());
            ps.setInt(4, item.getSellerId());

            return ps.executeUpdate() == 1;

        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    public boolean delete(int id, int sellerId) {
        String sql = "DELETE FROM items WHERE id=? AND seller_id=?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setInt(2, sellerId);

            return ps.executeUpdate() == 1;

        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }
}

