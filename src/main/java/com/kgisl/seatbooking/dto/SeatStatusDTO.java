package com.kgisl.seatbooking.dto;

public class SeatStatusDTO {
     private String seatNumber;
    private boolean booked;

    public SeatStatusDTO(String seatNumber, boolean booked) {
        this.seatNumber = seatNumber;
        this.booked = booked;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public boolean isBooked() {
        return booked;
    }
}
