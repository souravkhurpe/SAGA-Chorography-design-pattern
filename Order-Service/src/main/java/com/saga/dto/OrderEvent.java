package com.saga.dto;

import java.time.LocalDate;
import java.util.UUID;

import com.saga.Enum.OrderStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderEvent {
	
	private UUID orderEventId = UUID.randomUUID();
	
	private LocalDate orderEventDate= LocalDate.now();
	
	private OrderRequestDTO orderRequestDTO;
	
	private OrderStatus orderStatus;

}
