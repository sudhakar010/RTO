
//package com.project.rto;
//
//import com.project.rto.service.LoginService;
//
//import javax.swing.*;
//
//public class Login {
//    public static void main(String[] args) {
//        LoginService loginService = new LoginService();
//
//        System.out.println("==== RTO Management System ====");
//
//        // Username input via JOptionPane
//        String username = JOptionPane.showInputDialog(null, "Enter Username:");
//
//        // Password input via JPasswordField
//        JPasswordField passwordField = new JPasswordField();
//        passwordField.setEchoChar('*'); // mask input with *
//
//        int option = JOptionPane.showConfirmDialog(
//                null,
//                passwordField,
//                "Enter Password",
//                JOptionPane.OK_CANCEL_OPTION,
//                JOptionPane.PLAIN_MESSAGE
//        );
//
//        String password = "";
//        if (option == JOptionPane.OK_OPTION) {
//            password = new String(passwordField.getPassword());
//        } else {
//            JOptionPane.showMessageDialog(null, "❌ Login cancelled!");
//            return;
//        }
//
//        // Call your service
//        String role = loginService.login(username, password);
//
//        if (role == null) {
//            JOptionPane.showMessageDialog(null, "❌ Invalid credentials!");
//        } else if (role.equals("admin")) {
//            JOptionPane.showMessageDialog(null, "✅ Welcome Admin!");
//            RTOApp.main(null);
//        } else if (role.equals("user")) {
//            JOptionPane.showMessageDialog(null, "✅ Welcome User!");
//            UserApp.main(null);
//        }
//    }
//}
//


package com.project.rto;

import com.project.rto.service.LoginService;

import javax.swing.*;

public class Login {
    public static void showLogin() {
        LoginService loginService = new LoginService();

        // Username input
        String username = JOptionPane.showInputDialog(null, "Enter Username:");
        if (username == null) {
            JOptionPane.showMessageDialog(null, "❌ Login cancelled!");
            return;
        }

        // Password input using JPasswordField
        JPasswordField passwordField = new JPasswordField();
        passwordField.setEchoChar('*');

        int option = JOptionPane.showConfirmDialog(
                null,
                passwordField,
                "Enter Password",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (option != JOptionPane.OK_OPTION) {
            JOptionPane.showMessageDialog(null, "❌ Login cancelled!");
            return;
        }

        String password = new String(passwordField.getPassword());

        // Call the login service
        String role = loginService.login(username, password);

        if (role == null) {
            JOptionPane.showMessageDialog(null, "❌ Invalid credentials!");
        } else if (role.equals("admin")) {
            JOptionPane.showMessageDialog(null, "✅ Welcome Admin!");
            RTOApp.main(null); // Launch Admin menu
        } else if (role.equals("user")) {
            JOptionPane.showMessageDialog(null, "✅ Welcome User!");
            UserApp.main(null); // Launch User menu
        }
    }
}
