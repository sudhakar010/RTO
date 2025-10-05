package com.project.rto.service;

import java.util.Scanner;

import com.project.rto.dao.LicenseDAO;
import com.project.rto.dao.impl.LicenseDAOImpl;
import com.project.rto.model.License;

public class UserLicenseService {
	private static Scanner sc = new Scanner(System.in);
	private LicenseDAO Ldao = new LicenseDAOImpl();
	public void applyLicense() {
		System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter OwnerId ");
        String ownderId = sc.nextLine();
        
        System.out.print("Enter Type of Vehicle: (LMV/MCWG/etc):");
        String type = sc.nextLine();
        
		// unverified License
        Ldao.addUnverifiedLicense(username, Integer.parseInt(ownderId), type);
	}

	public void checkLicenseStatus() {
		System.out.print("Enter OwnerId ");
        String ownderId = sc.nextLine();
		boolean isUnverified = Ldao.checkLicenseStatus(Integer.parseInt(ownderId));
		
		if(isUnverified) {
			System.out.println("Your License is still in Verification Process.");
		} else {
			System.out.println("Your License is Verified. You can check details in License Details Section.");
		}
	}

	public void licenseDetails() {
		System.out.print("Enter OwnerId ");
        String ownderId = sc.nextLine();
		
        License l = Ldao.getLicenseById(Integer.parseInt(ownderId));
        System.out.println(l != null ? l.toString() : "No License Found");
	}

	public void applyRLicense() {
        
        System.out.print("Enter License Number: ");
        String Lnum = sc.nextLine();
		
        UserLicenseService uls = new UserLicenseService();
        uls.applyLicense();
	}
}
