package com.alpha.customerService.repository;

import java.sql.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.customerService.entity.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Integer> {
	List<Ticket> findByCustomer_Id(Long customerId);
	
	List<Ticket> findByCustomer_IdAndDateGreaterThanEqual(
            Long customerId, Date date);
}