package com.project.rto.dao.impl;

import com.project.rto.dao.LicenseDAO;
import com.project.rto.model.License;
import com.project.rto.ui.LicenseUI;
import com.project.rto.util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LicenseDAOImpl implements LicenseDAO {

	@Override
	public void addLicense(License license) {
		String sql = "INSERT INTO licenses (license_number, owner_id, type, issue_date, expiry_date) VALUES (?, ?, ?, ?, ?)";
		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setString(1, license.getLicenseNumber());
			ps.setInt(2, license.getOwnerId());
			ps.setString(3, license.getType());
			ps.setDate(4, java.sql.Date.valueOf(license.getIssueDate()));
			ps.setDate(5, java.sql.Date.valueOf(license.getExpiryDate()));

			ps.executeUpdate();
			System.out.println("✅ License added successfully.");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public License getLicenseById(int id) {
		String sql = "SELECT * FROM licenses WHERE license_id=?";
		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				return new License(rs.getInt("license_id"), rs.getString("license_number"), rs.getInt("owner_id"),
						rs.getString("type"), rs.getDate("issue_date").toLocalDate(),
						rs.getDate("expiry_date").toLocalDate());
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<License> getAllLicenses() {
		List<License> list = new ArrayList<>();
		String sql = "SELECT * FROM licenses";
		try (Connection conn = DBConnection.getConnection();
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(sql)) {
			while (rs.next()) {
				list.add(new License(rs.getInt("license_id"), rs.getString("license_number"), rs.getInt("owner_id"),
						rs.getString("type"), rs.getDate("issue_date").toLocalDate(),
						rs.getDate("expiry_date").toLocalDate()));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public void updateLicense(License license) {
		String sql = "UPDATE licenses SET license_number=?, owner_id=?, type=?, issue_date=?, expiry_date=? WHERE license_id=?";
		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, license.getLicenseNumber());
			ps.setInt(2, license.getOwnerId());
			ps.setString(3, license.getType());
			ps.setDate(4, java.sql.Date.valueOf(license.getIssueDate()));
			ps.setDate(5, java.sql.Date.valueOf(license.getExpiryDate()));
			ps.setInt(6, license.getLicenseId());
			ps.executeUpdate();
			System.out.println("✅ License updated successfully.");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteLicense(int id) {
		String sql = "DELETE FROM licenses WHERE license_id=?";
		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, id);
			ps.executeUpdate();
			System.out.println("✅ License deleted successfully.");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public boolean addUnverifiedLicense(String username, int ownerId, String vehicleType) {
		String sql = "INSERT INTO unverified_license (username, owner_id, vehicle_type) VALUES (?, ?, ?)";
		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setString(1, username);
			ps.setInt(2, ownerId);
			ps.setString(3, vehicleType);

			int rowsAffected = ps.executeUpdate();
			if (rowsAffected > 0) {
				System.out.println("✅ Unverified license added successfully.");
				return true;
			}
		} catch (SQLException e) {
			System.err.println("❌ Error adding unverified license: " + e.getMessage());
		}
		return false;
	}

	@Override
	public boolean checkLicenseStatus(int ownerId) {
		String sql = "SELECT * FROM unverified_license WHERE owner_id=?";
		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, ownerId);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				System.out.println("🔍 License is still under verification.");
				return true;
			} else {
				LicenseDAO dao = new LicenseDAOImpl();
				License l = dao.getLicenseById(ownerId);
				if(l != null) {
					System.out.println("✅ License is verified.");
					System.out.println(l.toString());
				}
				return false;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
		
	}

	@Override
	public void verifyLicense(int ownerId) {
	    String selectSql = "SELECT * FROM unverified_license WHERE owner_id=?";
	    String deleteSql = "DELETE FROM unverified_license WHERE owner_id=?";

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement selectPs = conn.prepareStatement(selectSql)) {

	        // Step 1: Check if unverified license exists
	        selectPs.setInt(1, ownerId);
	        ResultSet rs = selectPs.executeQuery();

	        if (rs.next()) {
	            System.out.println("🔹 Unverified license found. Please enter license details to verify.");

	            // Step 2: Collect license details and add license (uses its own connection)
	            LicenseUI.addLicenseFromBack();

	            // Step 3: Delete unverified license using a **new try-with-resources**
	            try (Connection delConn = DBConnection.getConnection();
	                 PreparedStatement deletePs = delConn.prepareStatement(deleteSql)) {

	                deletePs.setInt(1, ownerId);
	                deletePs.executeUpdate();
	            }

	            System.out.println("✅ License verified and removed from unverified table for Owner ID: " + ownerId);
	        } else {
	            System.out.println("❌ No unverified license found for Owner ID: " + ownerId);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}


}
