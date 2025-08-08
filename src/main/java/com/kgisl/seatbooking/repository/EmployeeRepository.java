package com.kgisl.seatbooking.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kgisl.seatbooking.model.Employees;

@Repository
public interface EmployeeRepository extends JpaRepository<Employees, String> {

 Employees findByEmployeeIdAndPassword(String employeeId, String password); 
 
}
