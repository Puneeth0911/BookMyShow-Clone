package com.alpha.customerService.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.customerService.dto.BookSeatDto;
import com.alpha.customerService.dto.CancellationDetailsDTO;
import com.alpha.customerService.dto.CreateCustomerDto;
import com.alpha.customerService.dto.MovieDto;
import com.alpha.customerService.dto.ResponseStructure;
import com.alpha.customerService.dto.SeatDto;
import com.alpha.customerService.entity.Customer;
import com.alpha.customerService.entity.Ticket;
import com.alpha.customerService.service.CustomerService;

import jakarta.validation.Valid;

@RestController
public class CustomerController {

	@Autowired
	private CustomerService customerservice;

	@PostMapping("/customer/createAccount")
//	http://localhost:8084/customer/createAccount
//	{"name":"Puneeth","mail":"Puneeth@gmail.com","phone":9399320400,"age":21,"gender":"male"}
	public ResponseEntity<ResponseStructure<Customer>> create(@RequestBody @Valid CreateCustomerDto c) {
		System.out.println("Customer Registered");
		return customerservice.createCustomerAccount(c);
	}

	@GetMapping("/customer/find")
//	http://localhost:8085/customers/find?id=1
	public ResponseEntity<ResponseStructure<Customer>> findCustomer(@RequestParam long id) {
		return customerservice.findCustomerById(id);
	}

	@DeleteMapping("/customer/delete")
//	http://localhost:8085/customer/delete?id=1
	public ResponseEntity<ResponseStructure<String>> deleteCustomer(@RequestParam long id) {
		return customerservice.deleteCustomer(id);
	}

	@GetMapping("/customer/findMovie")
	public MovieDto findMovie(@RequestParam String title) {
		return customerservice.findMovie(title);
	}

	@GetMapping("/customer/selectseat")
//	http://localhost:8084/customer/selectseat?showId=7
	public ResponseEntity<List<SeatDto>> selectSeat(@RequestParam long showId) {
		List<SeatDto> seats = customerservice.selectSeat(showId);
		return ResponseEntity.ok(seats);
	}

	@PostMapping("/customer/bookseat")
//	http://localhost:8084/customer/bookseat
//	{"customerId":2,"showId":8,"seats":["A2"]}
	public ResponseEntity<String> bookSeats(@RequestBody @Valid BookSeatDto dto) {
		customerservice.bookSeats(dto.getCustomerId(), dto.getShowId(), dto.getSeats());
		return ResponseEntity.ok("Booking details stored successfully");
	}

//	@PutMapping("/customer/bookticket/pay")
//	http://localhost:8084/customer/bookticket/pay?ticketId=203
//	public ResponseEntity<Ticket> bookTicketPayment(@RequestParam long ticketId) {
//		Ticket ticket = customerservice.bookTicketPayment(ticketId);
//		return ResponseEntity.ok(ticket);
//	}

	@PostMapping("/customer/confirmticket/pay")
//	http://localhost:8084/customer/confirmticket/pay?customerid=1
	public ResponseEntity<Ticket> confirmTicketPayment(@RequestParam long customerid) {
		Ticket ticket = customerservice.confirmTicketPayment(customerid);
		return ResponseEntity.ok(ticket);
	}

	@DeleteMapping("/cancelseatselectiontransaction")
//	http://localhost:8084/cancelseatselectiontransaction?customerid=103
	public ResponseEntity<List<Long>> cancelSeatSelectionTransaction(@RequestParam long customerid) {
		List<Long> showIds = customerservice.cancelSeatSelectionTransaction(customerid);
		return ResponseEntity.ok(showIds);
	}
	
	@GetMapping("/customer/ticketpurchase/history")
//	http://localhost:8084/customer/ticketpurchase/history?customerid=102
	public ResponseEntity<List<Ticket>> ticketPurchaseHistory(@RequestParam long customerid) {
		List<Ticket> ticketHistory = customerservice.ticketPurchaseHistory(customerid);
		return ResponseEntity.ok(ticketHistory);
	}

	@GetMapping("/customer/ticketpurchase/find")
//	http://localhost:8084/customer/ticketpurchase/find?ticketId=203
	public ResponseEntity<Ticket> findTicket(@RequestParam long ticketId) {
		Ticket ticket = customerservice.findTicketById(ticketId);
		return ResponseEntity.ok(ticket);
	}

	@GetMapping("/customer/ticketpurchase/upcoming")
//	http://localhost:8084/customer/ticketpurchase/upcoming?customerid=2
	public ResponseEntity<List<Ticket>> upcomingTickets(@RequestParam long customerid) {
		List<Ticket> tickets = customerservice.upcomingTickets(customerid);
		return ResponseEntity.ok(tickets);
	}

	@GetMapping("/customer/ticketpurchase/status")
//	http://localhost:8084/customer/ticketpurchase/status?ticketId=352
	public ResponseEntity<Boolean> checkTicketStatus(@RequestParam long ticketId) {
		boolean status = customerservice.checkTicketStatus(ticketId);
		return ResponseEntity.ok(status);
	}

	@DeleteMapping("/customer/ticket/cancel")
//	http://localhost:8084/customer/ticket/cancel?ticketId=404
	public ResponseEntity<String> cancelTicket(@RequestParam int ticketId) {
		String response = customerservice.cancelTicket(ticketId);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/customer/ticket/cancellation/details")
//	http://localhost:8084/customer/ticket/cancellation/details?ticketId=302
	public ResponseEntity<CancellationDetailsDTO> getCancellationDetails(
			@RequestParam int ticketId) {
	    CancellationDetailsDTO details =
	            customerservice.getCancellationDetails(ticketId);
	    return ResponseEntity.ok(details);
	}
	
	@GetMapping("/customer/ticket/refundstatus")
//	http://localhost:8084/customer/ticket/refundstatus?ticketId=404
	public ResponseEntity<String> getRefundStatus(@RequestParam int ticketId) {
	    String response = customerservice.getRefundStatus(ticketId);
	    return ResponseEntity.ok(response);
	}
}
