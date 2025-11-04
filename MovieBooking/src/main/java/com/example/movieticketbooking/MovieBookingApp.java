package com.example.movieticketbooking;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class MovieBookingApp {
	 private static Map<Movie, List<Seat>> movieSeats = new HashMap<>();
	    private static LinkedHashSet<Booking> bookingHistory = new LinkedHashSet<>();
	    private static Scanner sc = new Scanner(System.in);

	    public static void main(String[] args) {

	        initializeMovies();

	        int choice;
	        
	        do {
	            System.out.println("\n===== MOVIE TICKET BOOKING SYSTEM =====");
	            System.out.println("1. View Movies");
	            System.out.println("2. Book a Seat");
	            System.out.println("3. View Booking History");
	            System.out.println("4. Exit");
	            System.out.print("Enter your choice: ");
	            choice = sc.nextInt();
	            sc.nextLine();

	            switch (choice) {
	                case 1:
	                    displayMovies();
	                    break;
	                case 2:
	                    bookSeat();
	                    break;
	                case 3:
	                    showBookingHistory();
	                    break;
	                case 4:
	                    System.out.println("Thank you for using the Movie Ticket Booking System!");
	                    break;
	                default:
	                    System.out.println("Invalid choice. Please try again.");
	            }

	        } while (choice != 4);
	    }

	    private static void initializeMovies() {
	        Movie m1 = new Movie("M001", "Inception", "Sci-Fi");
	        Movie m2 = new Movie("M002", "Titanic", "Romance");

	        List<Seat> seats1 = new ArrayList<>();
	        for (int i = 1; i <= 5; i++) {
	            seats1.add(new Seat(i));
	        }

	        List<Seat> seats2 = new ArrayList<>();
	        for (int i = 1; i <= 4; i++) {
	            seats2.add(new Seat(i));
	        }

	        movieSeats.put(m1, seats1);
	        movieSeats.put(m2, seats2);
	    }

	    private static void displayMovies() {
	        System.out.println("\nAvailable Movies:");
	        for (Movie movie : movieSeats.keySet()) {
	            System.out.println(movie.getMovieId() + " - " + movie.getTitle() + " (" + movie.getGenre() + ")");
	        }
	    }

	    private static void bookSeat() {
	        displayMovies();
	        System.out.print("\nEnter Movie ID to book: ");
	        String movieId = sc.nextLine();

	        Movie selectedMovie = null;
	        for (Movie movie : movieSeats.keySet()) {
	            if (movie.getMovieId().equalsIgnoreCase(movieId)) {
	                selectedMovie = movie;
	                break;
	            }
	        }

	        if (selectedMovie == null) {
	            System.out.println("Invalid Movie ID!");
	            return;
	        }

	        List<Seat> seats = movieSeats.get(selectedMovie);
	        System.out.print("Available seats for " + selectedMovie.getTitle() + ": ");
	        for (Seat seat : seats) {
	            if (!seat.isBooked()) {
	                System.out.print(seat.getSeatNumber() + " ");
	            }
	        }
	        System.out.println();

	        System.out.print("Enter seat number to book: ");
	        int seatNumber = sc.nextInt();
	        sc.nextLine();

	        Seat selectedSeat = null;
	        for (Seat seat : seats) {
	            if (seat.getSeatNumber() == seatNumber && !seat.isBooked()) {
	                selectedSeat = seat;
	                break;
	            }
	        }

	        if (selectedSeat == null) {
	            System.out.println("Seat not available or already booked!");
	            return;
	        }

	        System.out.print("Enter your name: ");
	        String customerName = sc.nextLine();

	        selectedSeat.book();
	        String bookingId = "B" + (bookingHistory.size() + 1);
	        Booking booking = new Booking(bookingId, selectedMovie, seatNumber, customerName, LocalDateTime.now());
	        bookingHistory.add(booking);

	        System.out.println("✅ Seat " + seatNumber + " booked successfully for " + selectedMovie.getTitle() + "!");
	    }

	    private static void showBookingHistory() {
	        if (bookingHistory.isEmpty()) {
	            System.out.println("\nNo bookings found.");
	        } else {
	            System.out.println("\nBooking History:");
	            for (Booking booking : bookingHistory) {
	                System.out.println(booking);
	            }
	        }
	    }
}
