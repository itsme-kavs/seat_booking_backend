package com.kgisl.seatbooking.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Department {

    @Column(name = "floornumber")
    private int floorNumber;


    @Column(name = "wing")
    private String wing;


    @Column(name = "departmentname")
    private String departmentName;

    @Id
    @Column(name = "departmentid")
    private int departmentId;

    
    public Department() {
    }

    public Department(int floorNumber, String wing, String departmentName, int departmentId) {
        this.floorNumber = floorNumber;
        this.wing = wing;
        this.departmentName = departmentName;
        this.departmentId = departmentId;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    public String getWing() {
        return wing;
    }

    public void setWing(String wing) {
        this.wing = wing;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

}
