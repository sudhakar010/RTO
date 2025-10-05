package com.project.rto;

import com.project.rto.ui.FineUI;
import com.project.rto.ui.VehicleUI;
import com.project.rto.user.ui.UserVehicleUI;
import com.project.rto.user.ui.UserLicenseUI;
import com.project.rto.user.ui.UserFineUI;

import java.util.Scanner;

public class UserApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==== User Portal ====");
            System.out.println("1. View My Vehicle");
            System.out.println("2. View My License");
            System.out.println("3. View My Fines");
            System.out.println("4. Pay All Fines");
            System.out.println("5. Add a Vehicle");
            System.out.println("6. Licence");
            System.out.println("7. Exit");
            
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> {
                    UserVehicleUI.showMenu();
                }
                case 2 -> {
                    UserLicenseUI.showMenu();
                }
                case 3 -> {
                    UserFineUI.showMenu();
                }
                case 4 -> {
                    UserFineUI.showMenu();
                }
                case 5 -> {
                    UserVehicleUI.addVehicle();
                }
                case 6 -> {
                    UserLicenseUI.showMenu();
                    return;
                }
                case 7 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("❌ Invalid choice!");
            }

        }
    }
}
