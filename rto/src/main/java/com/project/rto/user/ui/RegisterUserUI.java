//package com.project.rto.user.ui;
//
//import java.io.IOException;
//import java.util.Scanner;
//
//import com.project.rto.model.User;
//import com.project.rto.service.UserService;
//import com.project.rto.util.MaskingPassword;
//
//public class RegisterUserUI {
//	 private static final Scanner sc = new Scanner(System.in);
//	    private static final UserService service = new UserService();
//
//	    public static void showRegister() throws IOException {
//	    	Scanner sc = new Scanner(System.in);
//
//	        System.out.print("Enter Username: ");
//	        String username = sc.nextLine();
//
//	        System.out.print("Enter Password: ");
//	        String password = sc.nextLine();
////	        String password = MaskingPassword.readPassword("Enter Password: ");
//
//	        System.out.print("Enster Phone: ");
//	        String phone = sc.nextLine();
//
//	        System.out.print("Enter Address: ");
//	        String address = sc.nextLine();
//
//	        // Validation
//	        if (username.isEmpty()) {
//	            System.out.println("❌ Username cannot be empty");
//	            showRegister();
//	            return;
//	        }
//
//	        // Password must be >8 characters and contain at least one special character
//	        if (password.length() <= 8 || !password.matches(".*[!@#$%^&*(),.?\":{}|<>].*")) {
//	            System.out.println("❌ Password must be more than 8 characters and contain at least one special character");
//	            showRegister();
//	            return;
//	        }
//
//	        // Phone number must be exactly 10 digits
//	        if (!phone.matches("\\d{10}")) {
//	            System.out.println("❌ Phone number must be exactly 10 digits");
//	            showRegister();
//	            return;
//	        }
//
//	        	
//	        
//
//	        User user = new User(username, password, "user", address, phone);
//	        boolean success = service.registerUser(user);
//
//	        if (success) {
//	            System.out.println("✅ User registered successfully!");
//	        } else {
//	            System.out.println("❌ Failed to register user. Try again.");
//	        }
//	    }
//}


package com.project.rto.user.ui;

import com.project.rto.model.User;
import com.project.rto.service.UserService;

import javax.swing.*;

public class RegisterUserUI {
    private static final UserService service = new UserService();

    public static void showRegister() {
        while (true) { // loop until valid input or cancel
            String username = JOptionPane.showInputDialog(null, "Enter Username:");
            if (username == null) {
                JOptionPane.showMessageDialog(null, "❌ Registration cancelled!");
                return;
            }
            if (username.isEmpty()) {
                JOptionPane.showMessageDialog(null, "❌ Username cannot be empty");
                continue;
            }

            // Password input using JPasswordField
            JPasswordField passwordField = new JPasswordField();
            passwordField.setEchoChar('*');
            int passOption = JOptionPane.showConfirmDialog(
                    null,
                    passwordField,
                    "Enter Password:",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );
            if (passOption != JOptionPane.OK_OPTION) {
                JOptionPane.showMessageDialog(null, "❌ Registration cancelled!");
                return;
            }
            String password = new String(passwordField.getPassword());

            // Confirm password
            JPasswordField confirmPasswordField = new JPasswordField();
            confirmPasswordField.setEchoChar('*');
            int confirmOption = JOptionPane.showConfirmDialog(
                    null,
                    confirmPasswordField,
                    "Confirm Password:",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );
            if (confirmOption != JOptionPane.OK_OPTION) {
                JOptionPane.showMessageDialog(null, "❌ Registration cancelled!");
                return;
            }
            String confirmPassword = new String(confirmPasswordField.getPassword());

            if (!password.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(null, "❌ Passwords do not match!");
                continue;
            }

            if (password.length() <= 8 || !password.matches(".*[!@#$%^&*(),.?\":{}|<>].*")) {
                JOptionPane.showMessageDialog(null,
                        "❌ Password must be more than 8 characters and contain at least one special character");
                continue;
            }

            String phone = JOptionPane.showInputDialog(null, "Enter Phone (10 digits):");
            if (phone == null) {
                JOptionPane.showMessageDialog(null, "❌ Registration cancelled!");
                return;
            }
            if (!phone.matches("\\d{10}")) {
                JOptionPane.showMessageDialog(null, "❌ Phone number must be exactly 10 digits");
                continue;
            }

            String address = JOptionPane.showInputDialog(null, "Enter Address:");
            if (address == null) {
                JOptionPane.showMessageDialog(null, "❌ Registration cancelled!");
                return;
            }

            // Create user object
            User user = new User(username, password, "user", address, phone);
            boolean success = service.registerUser(user);

            if (success) {
                JOptionPane.showMessageDialog(null, "✅ User registered successfully!");
            } else {
                JOptionPane.showMessageDialog(null, "❌ Failed to register user. Try again.");
            }
            return; // exit after successful registration
        }
    }
}
