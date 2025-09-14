package com.bluepal.dto;

import lombok.Data;

@Data
public class TicketPurchaseRequest {

	private Long eventId;
    private int quantity;
    private String paymentGateway;
    private String transactionId;
}
