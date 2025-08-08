package com.kgisl.seatbooking.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employees {

    @Id
    @Column(name = "employeeid")
    private String employeeId;

      @Column(name = "name")
    private String name;

    @Column(name = "email")
    private String email;

     @Column(name = "department_id")
    private int departmentId;

    @Column(name = "password")
    private String password;

    public Employees() {
    }

    public Employees(String employeeId, String name, String email, int departmentId, String password) {
        this.employeeId = employeeId;
        this.name = name;
        this.email = email;
        this.departmentId = departmentId;
        this.password= password;
    }


    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


}
