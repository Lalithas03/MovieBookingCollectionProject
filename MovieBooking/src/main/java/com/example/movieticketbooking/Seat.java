package com.example.movieticketbooking;

public class Seat {
	  private int seatNumber;
	    private boolean isBooked;
		public Seat(int seatNumber) {
			 
			this.seatNumber = seatNumber;
			this.isBooked = false;
		}
		public int getSeatNumber() {
			return seatNumber;
		}
		public boolean isBooked() {
			return isBooked;
		}

	    public void book() {
	        isBooked = true;
	    }
		@Override
		public String toString() {
			return "Seat [seatNumber=" + seatNumber + ", isBooked=" + isBooked + "]";
		}
	    
	    
	    

}
