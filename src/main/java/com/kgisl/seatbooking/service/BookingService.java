package com.kgisl.seatbooking.service;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import com.kgisl.seatbooking.dto.SeatStatusDTO;
import com.kgisl.seatbooking.model.Booking;
import com.kgisl.seatbooking.model.Employees;

public interface BookingService {
    boolean checkAlreadyBooked(String employeeId, LocalDate bookingDate);
    List<String> getAvailableSeats(int deptId, LocalDate bookingDate);
    Booking bookSeat(Booking booking);
    List<Booking> getBookingsByEmployee(String employeeId);
    boolean deleteBooking(String employeeId, LocalDate bookingDate);

   // public List<SeatStatusDTO> getSeatStatusByDeptAndDate(int deptId, LocalDate bookingDate);
   public List<SeatStatusDTO> getSeatStatus(int deptId, LocalDate bookingDate);

  
}
