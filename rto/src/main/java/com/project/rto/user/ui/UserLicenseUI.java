package com.project.rto.user.ui;

import com.project.rto.Login;
import com.project.rto.model.License;
import com.project.rto.service.LicenseService;
import com.project.rto.service.UserLicenseService;
import com.project.rto.ui.FineUI;
import com.project.rto.ui.LicenseUI;

import com.project.rto.ui.RegistrationUI;
import com.project.rto.ui.VehicleUI;

import java.util.Scanner;

public class UserLicenseUI {
    private static final UserLicenseService service = new UserLicenseService();
    private static final Scanner sc = new Scanner(System.in);

    public static void showMenu() {
    	 System.out.println("==== Choose Option ====");
         System.out.println("1. Apply For new License");
         System.out.println("2. Check License Status");
         System.out.println("3. License Details");
         System.out.println("4. License Renewal");
         System.out.println("5. Back");
         System.out.print("Enter Your Choice:");
         int ch = sc.nextInt();

         switch (ch) {
         case 1:
             service.applyLicense();
             break;
         case 2:
             service.checkLicenseStatus();
             break;
         case 3:
             service.licenseDetails();
             break;
         case 4:
             service.applyRLicense();
             break;
         case 5:
             System.out.println("👋 Exiting RTO Management System. Goodbye!");
             System.exit(0);
         default:
             System.out.println("❌ Invalid choice. Please try again.");
     }
    }
}
