package com.bluepal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bluepal.model.Ticket;
import com.bluepal.model.User;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long>{
	//List<Ticket> findByUser(User user);
	List<Ticket> findByUserId(Long userId);


}
