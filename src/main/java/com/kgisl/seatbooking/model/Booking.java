package com.kgisl.seatbooking.model;

import jakarta.persistence.*;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
@Entity
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;


    @Column(name = "employee_id")
    private String employeeId;

    
    @Column(name = "employee_name")
    private String employeeName;

    
    @Column(name = "dept_id")
    private int deptId;


    @Column(name = "bookingdate")
    @Temporal(TemporalType.DATE)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate bookingDate;

    @Column(name = "seatno")
    private String seatno;

  
    public Booking() {
    }

     public Booking(int id, String employeeId, String employeeName, int deptId, LocalDate bookingDate, String seatno) {
        this.id = id;
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.deptId = deptId;
        this.bookingDate = bookingDate;
        this.seatno = seatno;
    }

     public int getId() {
         return id;
     }

     public void setId(int id) {
         this.id = id;
     }

     public String getEmployeeId() {
         return employeeId;
     }

     public void setEmployeeId(String employeeId) {
         this.employeeId = employeeId;
     }

     public String getEmployeeName() {
         return employeeName;
     }

     public void setEmployeeName(String employeeName) {
         this.employeeName = employeeName;
     }

     public int getDeptId() {
         return deptId;
     }

     public void setDeptId(int deptId) {
         this.deptId = deptId;
     }

     public LocalDate getBookingDate() {
         return bookingDate;
     }

     public void setBookingDate(LocalDate bookingDate) {
         this.bookingDate = bookingDate;
     }

     public String getSeatno() {
         return seatno;
     }

     public void setSeatno(String seatno) {
         this.seatno = seatno;
     }
@Override
public String toString() {
    return "Booking{" +
            "id=" + id +
            ", employeeId='" + employeeId + '\'' +
            ", employeeName='" + employeeName + '\'' +
            ", deptId=" + deptId +
            ", bookingDate=" + bookingDate +
            ", seatno='" + seatno + '\'' +
            '}';
}

     
}
