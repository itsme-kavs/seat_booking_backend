package com.kgisl.seatbooking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kgisl.seatbooking.model.Employees;
import com.kgisl.seatbooking.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    
@Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public Employees login(String employeeId, String password) {
        return employeeRepository.findByEmployeeIdAndPassword(employeeId, password);
    }
}
