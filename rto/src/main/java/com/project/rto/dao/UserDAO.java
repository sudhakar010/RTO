package com.project.rto.dao;

import com.project.rto.model.User;

public interface UserDAO {
    boolean registerUser(User user);
    User login(String username, String password);
    int getMaxOwnerId();
    boolean addVehicleId(int userId, int vehicleId);
}
