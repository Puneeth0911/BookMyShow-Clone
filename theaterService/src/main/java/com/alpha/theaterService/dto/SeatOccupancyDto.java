package com.alpha.theaterService.dto;

public class SeatOccupancyDto {

    private long showId;
    private int totalSeats;
    private int bookedSeats;
    private int availableSeats;
    private double occupancyPercentage;
	public long getShowId() {
		return showId;
	}
	public void setShowId(long showId) {
		this.showId = showId;
	}
	public int getTotalSeats() {
		return totalSeats;
	}
	public void setTotalSeats(int totalSeats) {
		this.totalSeats = totalSeats;
	}
	public int getBookedSeats() {
		return bookedSeats;
	}
	public void setBookedSeats(int bookedSeats) {
		this.bookedSeats = bookedSeats;
	}
	public int getAvailableSeats() {
		return availableSeats;
	}
	public void setAvailableSeats(int availableSeats) {
		this.availableSeats = availableSeats;
	}
	public double getOccupancyPercentage() {
		return occupancyPercentage;
	}
	public void setOccupancyPercentage(double occupancyPercentage) {
		this.occupancyPercentage = occupancyPercentage;
	}

}