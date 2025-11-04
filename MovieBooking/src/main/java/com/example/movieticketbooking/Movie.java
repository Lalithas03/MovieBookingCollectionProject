package com.example.movieticketbooking;

import java.util.Objects;

public class Movie {
	private String movieId;
    private String title;
    private String genre;
    
	public Movie(String movieId, String title, String genre) {
 
		this.movieId = movieId;
		this.title = title;
		this.genre = genre;
	}

	public String getMovieId() {
		return movieId;
	}

	public void setMovieId(String movieId) {
		this.movieId = movieId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	@Override
	public String toString() {
		return "Movie [title=" + title + ", genre=" + genre + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(movieId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Movie)) {
			return false;
		}
		Movie other = (Movie) obj;
		return Objects.equals(movieId, other.movieId);
	}

	 
	
    

}
