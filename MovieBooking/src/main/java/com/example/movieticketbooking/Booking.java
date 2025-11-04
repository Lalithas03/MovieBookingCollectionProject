package com.example.movieticketbooking;

import java.time.LocalDateTime;

public class Booking {
    private String bookingId;
    private Movie movie;
    private int seatNumber;
    private String customerName;
    private LocalDateTime bookingTime;
	public Booking(String bookingId, Movie movie, int seatNumber, String customerName, LocalDateTime bookingTime) {
		this.bookingId = bookingId;
		this.movie = movie;
		this.seatNumber = seatNumber;
		this.customerName = customerName;
		this.bookingTime = bookingTime;
	}
	public String getBookingId() {
		return bookingId;
	}
	public Movie getMovie() {
		return movie;
	}
	public int getSeatNumber() {
		return seatNumber;
	}
	public String getCustomerName() {
		return customerName;
	}
	public LocalDateTime getBookingTime() {
		return bookingTime;
	}
	@Override
	public String toString() {
		return "Booking [bookingId=" + bookingId + ", movie=" + movie + ", seatNumber=" + seatNumber + ", customerName="
				+ customerName + ", bookingTime=" + bookingTime + "]";
	}
    

}
