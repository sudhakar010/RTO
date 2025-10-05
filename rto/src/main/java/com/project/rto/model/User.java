package com.project.rto.model;
import java.util.List;

public class User {
	private int UserId;
	private String username;
	private String password;
	private String role;
	private String address;
	private String phone;
	private int vehicleId; 
	
	

	public int getVehicleId() {
		return vehicleId;
	}
	public void setVehicleId(int vehicleId) {
		this.vehicleId = vehicleId;
	}

	public int getUserId() {
		return UserId;
	}

	public void setUserId(int userId) {
		UserId = userId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	@Override
	public String toString() {
		return "User [UserId=" + UserId + ", username=" + username  + ", role=" + role
				+ ", address=" + address + ", phone=" + phone + "]";
	}

	public User(String username, String password, String role, String address, String phone) {
		super();
		this.username = username;
		this.password = password;
		this.role = role;
		this.address = address;
		this.phone = phone;
	}

}