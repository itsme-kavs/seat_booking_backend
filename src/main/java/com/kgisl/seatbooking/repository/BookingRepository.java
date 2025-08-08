package com.kgisl.seatbooking.repository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.kgisl.seatbooking.model.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Integer>{
   
    //to ckeck if the employee has booked another seat on same day
    boolean existsByEmployeeIdAndBookingDate(String employeeId, LocalDate bookingDate);
    
    //to find all the booked seats of a department of specific date
    List<Booking> findByDeptIdAndBookingDate(int deptId, LocalDate bookingDate);

    //to find all the bookings of an employee by employee id
    List<Booking> findByEmployeeId(String employeeId);

     // to delete booking of an employee
    Booking findByEmployeeIdAndBookingDate(String employeeId, LocalDate bookingDate);

}
