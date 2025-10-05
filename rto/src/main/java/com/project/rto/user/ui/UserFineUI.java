package com.project.rto.user.ui;

import com.project.rto.model.Fine;
import com.project.rto.service.FineService;

import java.util.List;
import java.util.Scanner;

public class UserFineUI {
    private static final FineService service = new FineService();
    private static final Scanner sc = new Scanner(System.in);

    public static void showMenu() {
        System.out.print("Enter your Owner ID to view fines: ");
        int ownerId = sc.nextInt();
        List<Fine> fines = service.getFinesByOwnerId(ownerId);

        if (fines.isEmpty()) {
            System.out.println("✅ No fines found!");
        } else {
            System.out.println("=== Your Fines ===");
            fines.forEach(System.out::println);
        }
    }
    
    public static void payAllFines(int ownerId) {
		List<Fine> fines = service.getFinesByOwnerId(ownerId);

		if (fines.isEmpty()) {
			System.out.println("✅ No fines to pay!");
			return;
		}

		double totalAmount = fines.stream().mapToDouble(Fine::getAmount).sum();
		System.out.printf("Total amount to pay: %.2f\n", totalAmount);
		System.out.print("Do you want to pay all fines? (yes/no): ");
		String confirmation = sc.next();

		if (confirmation.equalsIgnoreCase("yes")) {
			service.payAllFinesByOwnerId(ownerId);
			System.out.println("✅ All fines paid successfully!");
		} else {
			System.out.println("❌ Payment cancelled.");
		}
	}
}
