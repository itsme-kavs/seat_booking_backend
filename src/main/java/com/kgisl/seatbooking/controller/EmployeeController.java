package com.kgisl.seatbooking.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kgisl.seatbooking.model.Employees;
import com.kgisl.seatbooking.service.EmployeeService;


@RestController
@RequestMapping("/employees")
@CrossOrigin(origins = "*")
public class EmployeeController {
    
    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Employees loginRequest) {
        Employees employee = employeeService.login(
            loginRequest.getEmployeeId(), loginRequest.getPassword());

        if (employee != null) {
            // Optional: avoid returning password
            employee.setPassword(null);
            return ResponseEntity.ok(employee);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                                 .body("Invalid employee ID or password");
        }
    }

    @PostMapping("/logout")
public ResponseEntity<String> logout(@RequestBody Map<String, String> request) {
    String employeeId = request.get("employeeId");
    return ResponseEntity.ok("Employee " + employeeId + " logged out successfully.");
}
}
