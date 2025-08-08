package com.kgisl.seatbooking.service;

import com.kgisl.seatbooking.model.Employees;

public interface EmployeeService {
    Employees login(String employeeId, String password);
}
