package com.alpha.customerService.entity;

import java.sql.Date;
import jakarta.persistence.Column;
import java.time.LocalDateTime;
import java.time.LocalTime;


import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Ticket {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
    private String username;
    private String seatno;
    private LocalTime showtime;          
    private String moviename;
    @Column(name = "screen_no")
    private int screenno;
    @Column(name = "total_amount")
    private double totalamount;
    private Date date;
    private String language;
    private LocalDateTime bookingDate;
    private boolean paymentStatus;
    @ManyToOne
    @JoinColumn(name="customer_id")
    @JsonIgnore
    private Customer customer;
    private long showId;
    
    private String ticketStatus = "BOOKED";
    private String refundStatus = "NOT_INITIATED";
    private LocalDateTime cancellationDate;
    
	public Ticket(int id, String username, String seatno, LocalTime showtime, String moviename, int screenno,
			double totalamount, Date date, String language, LocalDateTime bookingDate, boolean paymentStatus,
			Customer customer) {
		super();
		this.id = id;
		this.username = username;
		this.seatno = seatno;
		this.showtime = showtime;
		this.moviename = moviename;
		this.screenno = screenno;
		this.totalamount = totalamount;
		this.date = date;
		this.language = language;
		this.bookingDate = bookingDate;
		this.paymentStatus = paymentStatus;
		this.customer = customer;
	}
	public Ticket() {
		super();
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getSeatno() {
		return seatno;
	}
	public void setSeatno(String seatno) {
		this.seatno = seatno;
	}
	public LocalTime getShowtime() {
		return showtime;
	}
	public void setShowtime(LocalTime showtime) {
		this.showtime = showtime;
	}
	public String getMoviename() {
		return moviename;
	}
	public void setMoviename(String moviename) {
		this.moviename = moviename;
	}
	public int getScreenno() {
		return screenno;
	}
	public void setScreenno(int screenno) {
		this.screenno = screenno;
	}
	public double getTotalamount() {
		return totalamount;
	}
	public void setTotalamount(double totalamount) {
		this.totalamount = totalamount;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	public LocalDateTime getBookingDate() {
		return bookingDate;
	}
	public void setBookingDate(LocalDateTime bookingDate) {
		this.bookingDate = bookingDate;
	}
	public boolean isPaymentStatus() {
		return paymentStatus;
	}
	public void setPaymentStatus(boolean paymentStatus) {
		this.paymentStatus = paymentStatus;
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	
	public String getTicketStatus() {
	    return ticketStatus;
	}

	public void setTicketStatus(String ticketStatus) {
	    this.ticketStatus = ticketStatus;
	}

	public String getRefundStatus() {
	    return refundStatus;
	}

	public void setRefundStatus(String refundStatus) {
	    this.refundStatus = refundStatus;
	}

	public LocalDateTime getCancellationDate() {
	    return cancellationDate;
	}

	public void setCancellationDate(LocalDateTime cancellationDate) {
	    this.cancellationDate = cancellationDate;
	}
	
	public long getShowId() {
	    return showId;
	}

	public void setShowId(long showId) {
	    this.showId = showId;
	}
}