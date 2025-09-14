package com.bluepal.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Ticket implements Serializable{

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	  @ToString.Exclude
    @ManyToOne
    private User user;

    @ManyToOne
    private Event event;

    private int quantity;

    private double totalPrice;

    private String paymentStatus; // e.g. PAID, FAILED

    private String paymentGateway; // STRIPE, RAZORPAY

    private String transactionId;

    private LocalDateTime purchasedAt;

    
}
