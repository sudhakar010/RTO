//package com.project.rto;
//
//import java.io.IOException;
//import java.util.Scanner;
//
//import com.project.rto.user.ui.RegisterUserUI;
//
///**
// * Hello world!
// *
// */
//public class App {
//	public static void main(String[] args) throws IOException {
//		Scanner sc = new Scanner(System.in);
//
//		while (true) {
//			System.out.println("==== RTO Management System ====");
//			System.out.println("1. Login");
//			System.out.println("2. Register ");
//			System.out.println("3. Exit");
//			System.out.print("Enter Your Choice:");
//			int ch = sc.nextInt();
//
//			if (ch == 1) {
//				Login.main(null);
//			} else if (ch == 2) {
//				RegisterUserUI.showRegister();
//			} else if (ch == 3) {
//				break;
//			} else {
//				System.out.print("Invalid Choice");
//			}
//
//		}
//	}
//}

package com.project.rto;

import com.project.rto.user.ui.RegisterUserUI;

import java.io.IOException;

import javax.swing.*;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
			try {
				showMainMenu();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		});
    }

    private static void showMainMenu() throws IOException {
        while (true) {
            String[] options = {"Login", "Register", "Exit"};

            int choice = JOptionPane.showOptionDialog(
                    null,
                    "==== RTO Management System ====",
                    "Main Menu",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            if (choice == 0) {
                Login.showLogin();
            } else if (choice == 1) {
                RegisterUserUI.showRegister();
            } else if (choice == 2 || choice == JOptionPane.CLOSED_OPTION) {
                JOptionPane.showMessageDialog(null, "Exiting...");
              
                System.exit(0);
            } else {
                JOptionPane.showMessageDialog(null, "Invalid choice!");
            }
        }
    }
}

