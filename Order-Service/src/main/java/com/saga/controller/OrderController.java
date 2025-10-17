package com.saga.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.saga.dto.OrderRequestDTO;
import com.saga.entity.PurchaseOrder;
import com.saga.service.OrderService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/order")
@Slf4j
public class OrderController {

	@Autowired
	private OrderService service;

	@PostMapping("/create")
	public ResponseEntity<PurchaseOrder> createOrder(@RequestBody OrderRequestDTO orderRequestDTO) {

		log.info("order request DTO: " + orderRequestDTO);

		PurchaseOrder purchaseOrder = service.createOrder(orderRequestDTO);

		return new ResponseEntity<PurchaseOrder>(purchaseOrder, HttpStatus.OK);

	}
}
