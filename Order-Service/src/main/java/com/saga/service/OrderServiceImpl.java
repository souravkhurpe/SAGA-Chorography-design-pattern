package com.saga.service;

import javax.transaction.Transactional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.saga.Enum.OrderStatus;
import com.saga.Enum.PaymentStatus;
import com.saga.dto.OrderEvent;
import com.saga.dto.OrderRequestDTO;
import com.saga.dto.PaymentEvent;
import com.saga.entity.PurchaseOrder;
import com.saga.repo.OrderRepo;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OrderServiceImpl implements OrderService {

	@Autowired
	private OrderRepo repo;

	@Autowired
	private ModelMapper mapper;

	@Autowired
	private KafkaTemplate<String, OrderEvent> kafkaTemplet;

	@Override
	@Transactional
	public PurchaseOrder createOrder(OrderRequestDTO orderRequestDTO) {

		PurchaseOrder purchaseOrder = mapper.map(orderRequestDTO, PurchaseOrder.class);
		purchaseOrder.setOrderStatus(OrderStatus.ORDER_CREATED);

		PurchaseOrder order = repo.save(purchaseOrder);

		orderRequestDTO.setOrderId(order.getOrderId());

		kafkaTemplet.send("order-event", this.orderEvent(order));

		return purchaseOrder;

	}

	private OrderEvent orderEvent(PurchaseOrder purchaseOrder) {

		OrderEvent orderEvent = new OrderEvent();

		OrderRequestDTO orderRequestDTO = mapper.map(purchaseOrder, OrderRequestDTO.class);

		orderEvent.setOrderRequestDTO(orderRequestDTO);

		orderEvent.setOrderStatus(purchaseOrder.getOrderStatus());

		return orderEvent;

	}

	@KafkaListener(topics = "payment-event", groupId = "group-1")
	public PurchaseOrder PaymentEventConsumer(PaymentEvent paymentEvent) {

		log.info("payment event consume: " + paymentEvent);
		
		if(paymentEvent.getPaymentStatus().equals(PaymentStatus.PAYMENT_COMPLETED)) {
		
			PurchaseOrder purchaseOrder = repo.findById(paymentEvent.getPaymentRequestDTO().getOrderId()).get();

			purchaseOrder.setPaymentStatus(paymentEvent.getPaymentStatus());
			purchaseOrder.setOrderStatus(OrderStatus.ORDER_COMPLETED);
			PurchaseOrder save = repo.save(purchaseOrder);
			return save;
		}
		
		PurchaseOrder purchaseOrder = repo.findById(paymentEvent.getPaymentRequestDTO().getOrderId()).get();
		purchaseOrder.setPaymentStatus(paymentEvent.getPaymentStatus());
		purchaseOrder.setOrderStatus(OrderStatus.ORDER_CANCELLED);
		
		PurchaseOrder save = repo.save(purchaseOrder);
		return save;

	}

}
