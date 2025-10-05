package com.project.rto.service;

import com.project.rto.dao.RegistrationDAO;
import com.project.rto.dao.impl.RegistrationDAOImpl;
import com.project.rto.model.Registration;

import java.util.List;

public class RegistrationService {
    private RegistrationDAO dao = new RegistrationDAOImpl();

    public void addRegistration(Registration reg) { dao.addRegistration(reg); }
    public Registration getRegistrationById(int id) { return dao.getRegistrationById(id); }
    public List<Registration> getAllRegistrations() { return dao.getAllRegistrations(); }
    public void updateRegistration(Registration reg) { dao.updateRegistration(reg); }
    public void deleteRegistration(int id) { dao.deleteRegistration(id); }
}
