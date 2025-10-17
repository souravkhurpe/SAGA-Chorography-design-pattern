package com.saga.dto;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

import com.saga.Enum.OrderStatus;

public class OrderResponseDTO {

	private Integer userId;
	private Integer productId;
	private Integer amount;
	private Integer orderId;

	@Enumerated(EnumType.STRING)
	private OrderStatus orderStatus;
}
