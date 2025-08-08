package com.kgisl.seatbooking.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kgisl.seatbooking.dto.SeatStatusDTO;
import com.kgisl.seatbooking.model.Booking;
import com.kgisl.seatbooking.service.BookingService;

@RestController
@RequestMapping("/bookingseat")
@CrossOrigin(origins = "*")
public class BookingController {
   
    @Autowired
    private BookingService bookingService;

    // 1. Check if employee has already booked for the given date
    @GetMapping("/check-booking")
    public boolean checkAlreadyBooked(
            @RequestParam String employeeId,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate bookingDate) {
        return bookingService.checkAlreadyBooked(employeeId, bookingDate);
    }

    // 2. Get available seat numbers for a department on a specific date
    @GetMapping("/available-seats")
    public List<String> getAvailableSeats(
            @RequestParam int deptId,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate bookingDate) {
        return bookingService.getAvailableSeats(deptId, bookingDate);
    }

    // 3. Book a seat
    @PostMapping("/book")
    public Booking bookSeat(@RequestBody Booking booking) {
        return bookingService.bookSeat(booking);
    }

    // 4. Fetch all bookings of a specific employee
    @GetMapping("/bookings")
    public List<Booking> getBookings(@RequestParam String employeeId) {
        return bookingService.getBookingsByEmployee(employeeId);
    }

   // 5. Delete a booking for an employee on a specific date
@DeleteMapping("/delete")
public String deleteBooking(
        @RequestParam String employeeId,
        @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate bookingDate) {
    boolean isDeleted = bookingService.deleteBooking(employeeId, bookingDate);
    if (isDeleted) {
        return "Booking deleted successfully.";
    } else {
        return "Booking not found or could not be deleted.";
    }
}

//to get the seat status like booked and unbooked
@GetMapping("/seat-status")
public List<SeatStatusDTO> getSeatStatus(
        @RequestParam int deptId,
        @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate bookingDate) {
    return bookingService.getSeatStatus(deptId, bookingDate);
}



}
