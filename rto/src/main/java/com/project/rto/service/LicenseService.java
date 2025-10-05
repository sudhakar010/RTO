package com.project.rto.service;

import com.project.rto.dao.LicenseDAO;
import com.project.rto.dao.impl.LicenseDAOImpl;
import com.project.rto.model.License;
import java.util.List;

public class LicenseService {
    private LicenseDAO dao = new LicenseDAOImpl();

    public void addLicense(License license) { dao.addLicense(license); }
    public License getLicenseById(int id) { return dao.getLicenseById(id); }
    public List<License> getAllLicenses() { return dao.getAllLicenses(); }
    public void updateLicense(License license) { dao.updateLicense(license); }
    public void deleteLicense(int id) { dao.deleteLicense(id); }
	public void verifyLicense(int int1) {
		// TODO Auto-generated method stub
		dao.verifyLicense(int1);
	}
}
