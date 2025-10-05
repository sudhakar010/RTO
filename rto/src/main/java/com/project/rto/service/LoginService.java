package com.project.rto.service;

import com.project.rto.util.DBConnection;
import java.sql.*;

import com.project.rto.util.passencoder;

public class LoginService {
    public String login(String username, String pass) {
        String role = null;
        String sql = "SELECT password, role, user_id FROM users WHERE username=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
            	boolean passMatch = passencoder.matches(pass, rs.getString("password"));
            	if(passMatch) {
            		role = rs.getString("role"); // returns ADMIN or USER
            		System.out.println("Login successful for user_id: " + rs.getInt("user_id") + " with role: " + role);
            	}
            	else {
            		System.out.println("password mismatch");
            	}
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return role;
    }
}
