package com.project.rto.service;

import com.project.rto.dao.VehicleDAO;
import com.project.rto.dao.impl.UserDAOImpl;
import com.project.rto.dao.impl.VehicleDAOImpl;
import com.project.rto.model.Vehicle;

import java.util.List;

public class VehicleService {
    private final VehicleDAO dao = new VehicleDAOImpl();

    public void addVehicle(Vehicle vehicle) {
        dao.addVehicle(vehicle);
    }

    public Vehicle getVehicleById(int id) {
        return dao.getVehicleById(id);
    }

    public List<Vehicle> getAllVehicles() {
        return dao.getAllVehicles();
    }

    public void updateVehicle(Vehicle vehicle) {
        dao.updateVehicle(vehicle);
    }

    public void deleteVehicle(int id) {
        dao.deleteVehicle(id);
    }
    
    public void addVehiclebyUser(int uid, int vid) {
    	UserDAOImpl userdao = new UserDAOImpl();
        userdao.addVehicleId(uid, vid);
    }
}
