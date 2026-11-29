package com.alpha.customerService.dto;

public class CancellationDetailsDTO {

    private int ticketId;
    private String movieName;
    private String seatNo;
    private double totalAmount;
    private String ticketStatus;
    private boolean cancellationEligible;
    private String message;
	public int getTicketId() {
		return ticketId;
	}
	public void setTicketId(int ticketId) {
		this.ticketId = ticketId;
	}
	public String getMovieName() {
		return movieName;
	}
	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}
	public String getSeatNo() {
		return seatNo;
	}
	public void setSeatNo(String seatNo) {
		this.seatNo = seatNo;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getTicketStatus() {
		return ticketStatus;
	}
	public void setTicketStatus(String ticketStatus) {
		this.ticketStatus = ticketStatus;
	}
	public boolean isCancellationEligible() {
		return cancellationEligible;
	}
	public void setCancellationEligible(boolean cancellationEligible) {
		this.cancellationEligible = cancellationEligible;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}

}