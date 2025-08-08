package com.kgisl.seatbooking.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Seat {

    @Id
    @Column(name = "seatnumber")
    private String seatNumber;

    @Column(name = "deptid")
    private int deptId;

    public Seat() {
    }

    public Seat(String seatNumber, int deptId) {
        this.seatNumber = seatNumber;
        this.deptId = deptId;
    }



    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public int getDeptId() {
        return deptId;
    }

    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }

    

}
