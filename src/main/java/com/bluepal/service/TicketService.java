package com.bluepal.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bluepal.model.Event;
import com.bluepal.model.Ticket;
import com.bluepal.model.User;
import com.bluepal.repository.EventRepository;
import com.bluepal.repository.TicketRepository;
import com.bluepal.repository.UserRepository;

@Service
public class TicketService {


	    @Autowired
	    private TicketRepository ticketRepository;

	    @Autowired
	    private EventRepository eventRepository;

	    @Autowired
	    private UserRepository userRepository;

	    public Ticket purchaseTicket(Long userId, Long eventId, int quantity, String paymentGateway, String transactionId) {
	        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
	        System.out.println("user data is printed in service:"+user);
	        Event event = eventRepository.findById(eventId).orElseThrow(() -> new RuntimeException("Event not found"));
	        System.out.println("event data is printed in service:"+event);

	        double totalPrice = quantity * event.getTicketPrice();

	        Ticket ticket = new Ticket();
	        ticket.setUser(user);
	        ticket.setEvent(event);
	        ticket.setQuantity(quantity);
	        ticket.setTotalPrice(totalPrice);
	        ticket.setPaymentStatus("PAID");
	        ticket.setPaymentGateway(paymentGateway);
	        ticket.setTransactionId(transactionId);
	        ticket.setPurchasedAt(LocalDateTime.now());
	        
	        System.out.println("ticket data is printed here:"+ticket);
	        return ticketRepository.save(ticket);
	    }

//	    public List<Ticket> getUserTickets(Long userId) {
//	        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
//	        List<Ticket> tickets = ticketRepository.findByUserId(userId);
//
//	    }
	

public List<Ticket> getTicketsByUserId(Long userId) {
    // Ensure user exists
    User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

    // Fetch tickets using userId to avoid entity mismatch
    return ticketRepository.findByUserId(user.getId());
}
}



