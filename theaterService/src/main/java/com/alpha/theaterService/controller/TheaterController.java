package com.alpha.theaterService.controller;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.theaterService.dto.CreateTheaterDto;
import com.alpha.theaterService.dto.NewShowDto;
import com.alpha.theaterService.dto.ResponseStructure;
import com.alpha.theaterService.dto.SeatOccupancyDto;
import com.alpha.theaterService.dto.SeatStatusDto;
import com.alpha.theaterService.dto.UpdateShowDto;
import com.alpha.theaterService.dto.UpdateTheaterDto;
import com.alpha.theaterService.entity.Movie;
import com.alpha.theaterService.entity.Seat;
import com.alpha.theaterService.entity.Show;
import com.alpha.theaterService.entity.Theater;

import com.alpha.theaterService.service.AdminService;
import com.alpha.theaterService.service.TheaterService;

import jakarta.validation.Valid;

@RestController
public class TheaterController {

	@Autowired
	private TheaterService theaterservice;

	@Autowired
	private AdminService adminservice;

	// CREATE THEATER ACCOUNT
	@PostMapping("/theater/createaccount")
//	http://localhost:8085/theater/createaccount
//	{"name":"INOX Cinemas","description":"Premium Multiplex Theater","city":"Hyderabad","contactno":9123456780,"mailid":"inox@gmail.com","totalScreens":4,"status":"OPEN","address":{"street":"Madhapur Main Road","city":"Hyderabad","state":"Telangana","pincode":500081,"country":"India"}}
	public ResponseEntity<ResponseStructure<Theater>> createTheaterAccount(
	        @RequestBody @Valid CreateTheaterDto dto) {
	    System.out.println("Creating Theater Account");
	    return theaterservice.createTheaterAccount(dto);
	}

	// FIND THEATER
	@GetMapping("/theater/find")
//	http://localhost:8085/theater/find?id=52
	public ResponseEntity<ResponseStructure<Theater>> findTheater(@RequestParam long id) {
		System.out.println("Finding Theater with id " + id);
		return theaterservice.findTheater(id);
	}

	// DELETE THEATER
	@DeleteMapping("/theater/delete")
//	http://localhost:8085/theater/delete?id=102
	public ResponseEntity<ResponseStructure<String>> deleteTheater(@RequestParam long id) {
		return theaterservice.deleteTheater(id);
	}

	// GET ALL MOVIES
	@GetMapping("/theater/movie/all")
//	http://localhost:8085/theater/movie/all
	public ResponseEntity<ResponseStructure<List<Movie>>> getAllMovies() {
		return adminservice.getAllMovies();
	}

	// CREATE NEW SHOW
	@PostMapping("/theater/createNewShow")
//	http://localhost:8085/theater/createNewShow?theaterid=152
//	{"movieId":1,"title":"RRR","description":"Action Movie","duration":2.5,"language":"Telugu","screennumber":2,"date":"2026-11-25","time":"18:30:00","price":200.0,"capacity":30}
	public ResponseEntity<ResponseStructure<Show>> createNewShow(@RequestParam long theaterid,
			@RequestBody @Valid NewShowDto dto) {
		System.out.println("Creating New Show");
		return theaterservice.createNewShow(theaterid, dto);
	}

	// GET ALL PLAYING SHOWS
	@GetMapping("/theater/findAllPlayingShows")
//	http://localhost:8085/theater/findAllPlayingShows?theaterid=152
	public ResponseEntity<ResponseStructure<List<Show>>> getAllPlayingShows(@RequestParam long theaterid) {
		return theaterservice.getAllPlayingShows(theaterid);
	}

	// FIND SHOW BY ID
	@GetMapping("/theater/findShow")
//	http://localhost:8085/theater/findShow?showid=7
	public ResponseEntity<ResponseStructure<Show>> findShowById(@RequestParam long showid) {
		return theaterservice.findShowById(showid);
	}

	// UPDATE SHOW
	@PutMapping("/theater/updateShow")
//	http://localhost:8085/theater/updateShow?showid=2
//	{"date":"2026-11-20","time":"18:30:00","screennumber":3}
	public ResponseEntity<ResponseStructure<Show>> updateShow(@RequestParam long showid,
			@RequestBody @Valid UpdateShowDto dto) {

		return theaterservice.updateShow(showid, dto);
	}

	// FIND MOVIE BY TITLE
	@GetMapping("/findMovie")
//	http://localhost:8085/findMovie?title=RRR
	public Movie findMovie(@RequestParam String title) {
		return theaterservice.findMovie(title);
	}

	// BUY TICKETS - FIND AVAILABLE SHOWS
	@GetMapping("/customer/buytickets")
//	http://localhost:8085/customer/buytickets?moviename=Devara&language=Telugu&date=2026-11-20
	public ResponseEntity<ResponseStructure<List<Show>>> buyTickets(@RequestParam String moviename,
			@RequestParam String language, @RequestParam Date date) {
		return theaterservice.buyTickets(moviename, language, date);
	}

	// GET AVAILABLE SEATS (DATABASE + REDIS CHECK)
	@GetMapping({ "/shows/seats/available", "/availableseats" })
//	http://localhost:8085/shows/seats/available?showId=7
//	http://localhost:8085/availableseats?showId=7
	public ResponseEntity<List<Seat>> getAvailableSeats(@RequestParam long showId) {
		List<Seat> seats = theaterservice.getAvailableSeats(showId);
		return ResponseEntity.ok(seats);
	}

	// LOCK SELECTED SEATS
	@PostMapping("/shows/seats/lock")
//	http://localhost:8085/shows/seats/lock?showId=7&customerId=1
//	["A3","A4"]
	public ResponseEntity<List<Seat>> lockSeats(@RequestParam long showId, @RequestParam long customerId,
			@RequestBody List<String> seatNumbers) {

		List<Seat> seats = theaterservice.lockSeats(showId, customerId, seatNumbers);
		return ResponseEntity.ok(seats);
	}

	@PostMapping("/customer/buyticket")
//	http://localhost:8085/customer/buyticket?id=52&sid=7&seatno=A7
	public ResponseEntity<String> buyTicket(@RequestParam long id, @RequestParam long sid,
			@RequestParam String seatno) {

		String response = theaterservice.buyTicket(id, sid, seatno);
		return ResponseEntity.ok(response);
	}

	@PostMapping("/shows/seats/confirm")
	public ResponseEntity<String> confirmSeats(@RequestParam long showId, @RequestParam long customerId,
			@RequestBody List<String> seatNumbers) {
		String result = theaterservice.confirmSeats(showId, customerId, seatNumbers);
		return ResponseEntity.ok(result);
	}

	@PatchMapping("/theater/updateAccount")
//	http://localhost:8085/theater/updateAccount?theaterid=252
//	{"name":"INOX Cinemas","description":"Premium Multiplex Theater","city":"Hyderabad","contactno":9123456780,"mailid":"inox@gmail.com"}
	public ResponseEntity<ResponseStructure<Theater>> updateTheaterAccount(@RequestParam long theaterid,
			@RequestBody @Valid UpdateTheaterDto dto) {
		return theaterservice.updateTheaterAccount(theaterid, dto);
	}

	@DeleteMapping("/theater/show/delete")
	public ResponseEntity<Object> deleteShow(@RequestParam long theaterid, @RequestParam long showid) {
		return theaterservice.deleteShow(theaterid, showid);
	}

	@GetMapping("/theater/show/findByDate")
//	http://localhost:8085/theater/show/findByDate?theaterid=152&date=2026-11-20
	public List<Show> findByDate(@RequestParam long theaterid, @RequestParam String date) {
		return theaterservice.findByDate(theaterid, date);
	}

	@GetMapping("/theater/show/findByMovie")
//	http://localhost:8085/theater/show/findByMovie?theaterid=152&title=RRR
	public List<Show> findShowsByMovie(@RequestParam long theaterid, @RequestParam String title) {
		return theaterservice.findShowsByMovie(theaterid, title);
	}

	@GetMapping("/theater/show/findByScreen")
//	http://localhost:8085/theater/show/findByScreen?theaterid=152&screennumber=1
	public List<Show> findShowsByScreen(@RequestParam long theaterid, @RequestParam int screennumber) {
		return theaterservice.findShowsByScreen(theaterid, screennumber);
	}

	@GetMapping("/theater/show/details")
//	http://localhost:8085/theater/show/details?theaterid=152&showid=3
	public Show getShowDetails(@RequestParam long theaterid, @RequestParam long showid) {
		return theaterservice.getShowDetails(theaterid, showid);
	}

	@DeleteMapping("/show/seats/cancel")
	public ResponseEntity<List<Long>> cancelSeatSelection(@RequestParam long customerId) {
		List<Long> showIds = theaterservice.cancelSeatSelection(customerId);
		return ResponseEntity.ok(showIds);
	}

	@PutMapping("/shows/seats/release")
	public ResponseEntity<String> releaseSeats(@RequestParam long showId, @RequestBody List<String> seatNumbers) {
		String response = theaterservice.releaseSeats(showId, seatNumbers);
		return ResponseEntity.ok(response);
	}

	// UPDATE SHOW STATUS
	@PutMapping("/theater/show/updatestatus")
//	http://localhost:8085/theater/show/updatestatus?showid=6&status=ACTIVE
	public ResponseEntity<ResponseStructure<Show>> updateShowStatus(@RequestParam long showid,
			@RequestParam String status) {
		return theaterservice.updateShowStatus(showid, status);
	}

	// GET SEAT OCCUPANCY STATISTICS
	@GetMapping("/theater/show/occupancy")
//	http://localhost:8085/theater/show/occupancy?showid=7
	public ResponseEntity<ResponseStructure<SeatOccupancyDto>> getSeatOccupancy(@RequestParam long showid) {
		return theaterservice.getSeatOccupancy(showid);
	}

	// GET COMPLETE SEAT LAYOUT
	@GetMapping("/theater/show/seatLayout")
//	http://localhost:8085/theater/show/seatLayout?showid=7
	public ResponseEntity<ResponseStructure<List<Seat>>> getSeatLayout(@RequestParam long showid) {
		return theaterservice.getSeatLayout(showid);
	}

	// GET ALREADY BOOKED SEATS
	@GetMapping("/theater/show/bookedSeats")
//	http://localhost:8085/theater/show/bookedSeats?showid=8
	public ResponseEntity<ResponseStructure<List<Seat>>> getBookedSeats(@RequestParam long showid) {
		return theaterservice.getBookedSeats(showid);
	}

	// GET TEMPORARILY LOCKED SEATS
	@GetMapping("/theater/show/lockedSeats")
//	http://localhost:8085/theater/show/lockedSeats?showid=8
	public ResponseEntity<ResponseStructure<List<Seat>>> getLockedSeats(@RequestParam long showid) {
		return theaterservice.getLockedSeats(showid);
	}

	@GetMapping("/theater/show/seatStatus")
//	http://localhost:8085/theater/show/seatStatus?showid=8
	public ResponseEntity<ResponseStructure<List<SeatStatusDto>>> getSeatStatus(@RequestParam long showid) {
		return theaterservice.getSeatStatus(showid);
	}
}
