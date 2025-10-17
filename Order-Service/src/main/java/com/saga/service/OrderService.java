package com.saga.service;

import com.saga.dto.OrderRequestDTO;
import com.saga.dto.PaymentEvent;
import com.saga.entity.PurchaseOrder;

public interface OrderService {

	PurchaseOrder createOrder(OrderRequestDTO orderRequestDTO);
	public PurchaseOrder PaymentEventConsumer(PaymentEvent paymentEvent);

}
