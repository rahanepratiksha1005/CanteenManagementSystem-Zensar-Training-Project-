package com.acc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class FoodDAO {

    // ADD FOOD
    public static void addFood(int id, String name, int price) {
        Connection con = DBConnection.getConnection();
        if (con == null) {
            System.out.println("Database not connected");
            return;
        }

        try {
            String sql = "INSERT INTO food_items (food_id, food_name, price) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, price);

            ps.executeUpdate();
            System.out.println("Food added successfully");

            con.close();
        } catch (Exception e) {
            System.out.println("Add Error: " + e.getMessage());
        }
    }

    // VIEW FOOD
    public static void viewFood() {
        Connection con = DBConnection.getConnection();
        if (con == null) {
            System.out.println("Database not connected");
            return;
        }

        try {
            String sql = "SELECT * FROM food_items";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            boolean found = false;
            System.out.println("\n--- FOOD ITEMS ---");
            while (rs.next()) {
                found = true;
                System.out.println(
                        rs.getInt("food_id") + " | " +
                        rs.getString("food_name") + " | " +
                        rs.getInt("price")
                );
            }

            if (!found) {
                System.out.println("No food items found");
            }

            con.close();
        } catch (Exception e) {
            System.out.println("View Error: " + e.getMessage());
        }
    }

    // UPDATE FOOD PRICE
    public static void updateFoodPrice(int id, int newPrice) {
        Connection con = DBConnection.getConnection();
        if (con == null) {
            System.out.println("Database not connected");
            return;
        }

        try {
            String sql = "UPDATE food_items SET price=? WHERE food_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, newPrice);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Food price updated");
            } else {
                System.out.println("Food ID not found");
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Update Error: " + e.getMessage());
        }
    }

    // DELETE FOOD
    public static void deleteFood(int id) {
        Connection con = DBConnection.getConnection();
        if (con == null) {
            System.out.println("Database not connected");
            return;
        }

        try {
            String sql = "DELETE FROM food_items WHERE food_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Food deleted");
            } else {
                System.out.println("Food ID not found");
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Delete Error: " + e.getMessage());
        }
    }
}