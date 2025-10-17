package com.saga.dto;

import java.time.LocalDate;
import java.util.UUID;

import com.saga.Enum.PaymentStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class PaymentEvent {

	private UUID eventId = UUID.randomUUID();
	
	private LocalDate paymentEventDate = LocalDate.now();
	
	private PaymentRequestDTO paymentRequestDTO;
	
	private PaymentStatus paymentStatus;
	
}
