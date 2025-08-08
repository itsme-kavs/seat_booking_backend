package com.kgisl.seatbooking.service;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kgisl.seatbooking.dto.SeatStatusDTO;
import com.kgisl.seatbooking.model.Booking;
import com.kgisl.seatbooking.model.Employees;
import com.kgisl.seatbooking.model.Seat;
import com.kgisl.seatbooking.repository.BookingRepository;
import com.kgisl.seatbooking.repository.EmployeeRepository;
import com.kgisl.seatbooking.repository.SeatRepository;

@Service
public class BookingServiceImpl implements BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private SeatRepository seatRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public boolean checkAlreadyBooked(String employeeId, LocalDate bookingDate) {
        return bookingRepository.existsByEmployeeIdAndBookingDate(employeeId, bookingDate);
    }

    @Override
    public List<String> getAvailableSeats(int deptId, LocalDate bookingDate) {
        List<Seat> allSeats = seatRepository.findByDeptId(deptId);
            System.out.println("All seats: " + allSeats.stream().map(Seat::getSeatNumber).toList());

        List<Booking> bookedSeats = bookingRepository.findByDeptIdAndBookingDate(deptId, bookingDate);
            System.out.println("Booked seats: " + bookedSeats);


        //to get booked seat numbers from booking object
        Set<String> bookedSeatNumbers = bookedSeats.stream()
                .map(Booking::getSeatno)
                .collect(Collectors.toSet());


                // From all seats, extract seat numbers
                // Filters out any seat numbers that are already booked
                // Returns the available seat numbers as a list.
        return allSeats.stream()
                .map(Seat::getSeatNumber)
                .filter(seat -> !bookedSeatNumbers.contains(seat))
                .collect(Collectors.toList());
    }

    @Override
    public Booking bookSeat(Booking booking) {
        System.out.println("Saving booking: " + booking);
        return bookingRepository.save(booking);
    }

    @Override
    public List<Booking> getBookingsByEmployee(String employeeId) {
        return bookingRepository.findByEmployeeId(employeeId);
    }



    @Override
public boolean deleteBooking(String employeeId, LocalDate bookingDate) {
    Booking booking = bookingRepository.findByEmployeeIdAndBookingDate(employeeId, bookingDate);
    if (booking != null) {
        bookingRepository.delete(booking);
        return true;
    }
    return false;
}

@Override
public List<SeatStatusDTO> getSeatStatus(int deptId, LocalDate bookingDate) {
    // Get all seats in the department
    List<Seat> allSeats = seatRepository.findByDeptId(deptId);

    // Get booked seat numbers for that date
    List<Booking> bookedSeats = bookingRepository.findByDeptIdAndBookingDate(deptId, bookingDate);
    Set<String> bookedSeatNumbers = bookedSeats.stream()
            .map(Booking::getSeatno)
            .collect(Collectors.toSet());

    // Build status list
    return allSeats.stream()
            .map(seat -> new SeatStatusDTO(seat.getSeatNumber(), bookedSeatNumbers.contains(seat.getSeatNumber())))
            .collect(Collectors.toList());
}

 


}
