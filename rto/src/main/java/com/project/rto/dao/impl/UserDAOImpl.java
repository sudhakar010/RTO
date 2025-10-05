package com.project.rto.dao.impl;

import com.project.rto.dao.UserDAO;
import com.project.rto.model.User;
import com.project.rto.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.project.rto.util.passencoder;

public class UserDAOImpl implements UserDAO {

    @Override
    public boolean registerUser(User user) {
        String sql = "INSERT INTO users (username, password, role, phone, address) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getUsername());
            String encodedPass = passencoder.encodePassword(user.getPassword());
            ps.setString(2, encodedPass);  // In production, hash password!
            ps.setString(3, user.getRole());      // usually "user"
            ps.setString(4, user.getPhone());
            ps.setString(5, user.getAddress());
            
//            System.out.println(user.toString());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.err.println("❌ Error registering user: " + e.getMessage());
            return false;
        }
    }
    
//    @Override
//    public boolean registerUser(User user) {
//        try (Connection conn = DBConnection.getConnection()) {
//            
//            int ownerId = user.getOwnerId();
//
//            // Step 1: If ownerId is 0 or null, create a new Owner
//            if (ownerId == 0) {
//                String insertOwnerSql = "INSERT INTO owners (name, email, phone) VALUES (?, ?, ?)";
//                try (PreparedStatement psOwner = conn.prepareStatement(insertOwnerSql, Statement.RETURN_GENERATED_KEYS)) {
//                    psOwner.setString(1, user.getOwnerName());
//                    psOwner.setString(2, user.getOwnerEmail());
//                    psOwner.setString(3, user.getOwnerPhone());
//                    psOwner.executeUpdate();
//
//                    ResultSet rs = psOwner.getGeneratedKeys();
//                    if (rs.next()) {
//                        ownerId = rs.getInt(1); // get the auto-generated owner_id
//                    }
//                }
//            }
//
//            // Step 2: Insert user with ownerId
//            String insertUserSql = "INSERT INTO users (username, password, role, owner_id) VALUES (?, ?, ?, ?)";
//            try (PreparedStatement psUser = conn.prepareStatement(insertUserSql)) {
//                psUser.setString(1, user.getUsername());
//                psUser.setString(2, passencoder.encodePassword(user.getPassword()));
//                psUser.setString(3, user.getRole());
//                psUser.setInt(4, ownerId);
//                return psUser.executeUpdate() > 0;
//            }
//
//        } catch (Exception e) {
//            System.err.println("❌ Error registering user: " + e.getMessage());
//            return false;
//        }
//    }

    
    @Override
    public User login(String username, String password) {
        String sql = "SELECT * FROM users WHERE username=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String storedPassword = rs.getString("password");

                // Validate the password
                if (passencoder.matches(password, storedPassword)) {
                    return new User(
                            rs.getString("username"),
                            rs.getString("password"),
                            rs.getString("role"),
                            rs.getString("address"),
                            rs.getString("phone")
                    );
                }
            }
        } catch (Exception e) {
            System.err.println("❌ Login failed: " + e.getMessage());
        }
        return null;
    }


    @Override
    public int getMaxOwnerId() {
        int maxOwnerId = 0; // default value if no rows

        String sql = "SELECT MAX(owner_id) AS maxId FROM users";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                maxOwnerId = rs.getInt("maxId");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return maxOwnerId;
    }
    
    public boolean addVehicleId(int userId, int vehicleId) {
        String sql = "UPDATE users SET vehicle_id = ? WHERE user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, vehicleId);
            ps.setInt(2, userId);

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.err.println("❌ Error adding vehicle ID: " + e.getMessage());
            return false;
        }
    }




}
