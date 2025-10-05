package com.project.rto.user.ui;

import com.project.rto.model.Vehicle;
import com.project.rto.service.VehicleService;

import java.util.Scanner;

public class UserVehicleUI {
    private static final VehicleService service = new VehicleService();
    private static final Scanner sc = new Scanner(System.in);

    public static void showMenu() {
        System.out.print("Enter your User ID: ");
        int id = sc.nextInt();
        Vehicle v = service.getVehicleById(id);

        if (v != null) {
            System.out.println("=== Your Vehicle Details ===");
            System.out.println(v.toString());
        } else {
            System.out.println("❌ Vehicle not found!");
        }
    }
    
    public static void addVehicle() {
        
        System.out.print("Enter user ID: ");
        int uId = sc.nextInt();
        System.out.print("Enter vehicle Id: ");
        int vID = sc.nextInt();
        
        sc.nextLine();
        
        
        service.addVehiclebyUser(uId, vID);
    }
}
