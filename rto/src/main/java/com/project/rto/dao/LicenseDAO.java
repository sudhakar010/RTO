package com.project.rto.dao;

import com.project.rto.model.License;
import java.util.List;

public interface LicenseDAO {
    void addLicense(License license);
    License getLicenseById(int id);
    List<License> getAllLicenses();
    void updateLicense(License license);
    void deleteLicense(int id);
    public boolean addUnverifiedLicense(String username, int ownerId, String vehicleType);
	boolean checkLicenseStatus(int ownerId);
	void verifyLicense(int int1);
}
