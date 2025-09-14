package com.bluepal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bluepal.dto.TicketPurchaseRequest;
import com.bluepal.model.Event;
import com.bluepal.model.Ticket;
import com.bluepal.model.User;
import com.bluepal.repository.EventRepository;
import com.bluepal.repository.TicketRepository;
import com.bluepal.repository.UserRepository;
import com.bluepal.service.TicketService;

@RestController
@RequestMapping("/api/ticket")
@CrossOrigin(origins = "http://localhost:3000")
public class TicketController {
	
	@Autowired
    private TicketService ticketService;
	@Autowired
	private TicketRepository ticketRepository;
	
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private EventRepository eventRepository;

	@PostMapping("/purchase/{userId}/{eventId}")
	public ResponseEntity<String> purchaseTicket(@PathVariable Long userId, @PathVariable Long eventId) {
	    ticketService.purchaseTicket(userId, eventId, 1, "Manual", "TXN123456");
	  //  System.out.println("ticket data is coming from fronted:"+ti);
	    return ResponseEntity.ok("Ticket purchased successfully!");
	}


//	@GetMapping("/my-tickets")
//	public ResponseEntity<List<Ticket>> getMyTickets(Authentication authentication) {
//	    String email = authentication.getName(); // Get email/username from token
//	    System.out.println("email data will be printed here:"+email);
//	    User user = userRepository.findByEmail(email);
//	    
//	                  //.orElseThrow(() -> new RuntimeException("User not found"));
//        System.out.println("here user data will be printed:"+user);
//	    List<Ticket> tickets = ticketRepository.findByUser(user);
//	    System.out.println("ticket will be printed here:"+tickets);
//	    return ResponseEntity.ok(tickets);
//	}
	
	@GetMapping("/my-tickets")
	public ResponseEntity<List<Ticket>> getMyTickets(Authentication authentication) {
	    String email = authentication.getName();
	    System.out.println("emailllllaaaaaaaaaaaaaaaaaaaaaaaaaaa"+email);
	    User user = userRepository.findByEmail(email);
	    System.out.println("user data =======>:"+user);
	    
	    if (user == null) {
	        throw new RuntimeException("User not found with email: " + email);
	    }
	    List<Ticket> tickets = ticketRepository.findByUserId(user.getId());
	    System.out.println("ticket data will be printed here:"+tickets);
	    return ResponseEntity.ok(tickets);
	}


}


