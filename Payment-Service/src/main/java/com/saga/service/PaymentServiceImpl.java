package com.saga.service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.annotation.PostConstruct;
import javax.transaction.Transactional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.saga.Enum.OrderStatus;
import com.saga.Enum.PaymentStatus;
import com.saga.dto.OrderEvent;
import com.saga.dto.PaymentEvent;
import com.saga.dto.PaymentRequestDTO;
import com.saga.entity.UserBalance;
import com.saga.entity.UserTransaction;
import com.saga.repo.UserBalanceRepo;
import com.saga.repo.UserTransactionRepo;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class PaymentServiceImpl implements PaymentService {

	@Autowired
	private UserBalanceRepo userBalanceRepo;

	@Autowired
	private UserTransactionRepo userTransactionRepo;

	@Autowired
	private ModelMapper mapper;

	@Autowired
	private KafkaTemplate<String, PaymentEvent> kafkaTemplet;

	@PostConstruct
	public void initUserBalanceInDB() {

		List<UserBalance> saveAll = userBalanceRepo.saveAll(Stream.of(new UserBalance(1, 5000)

				, new UserBalance(2, 10000), new UserBalance(3, 50000)

		).collect(Collectors.toList()));

	}

	@KafkaListener(topics = "order-event", groupId = "group-1")
	@Transactional
	public void orderEventConsumer(OrderEvent consumerDTO) {

		System.out.println("Hello");
		log.info("consume from order-event: " + consumerDTO);

		PaymentRequestDTO paymentRequestDTO = new PaymentRequestDTO();

		paymentRequestDTO.setUserId(consumerDTO.getOrderRequestDTO().getUserId());
		paymentRequestDTO.setOrderId(consumerDTO.getOrderRequestDTO().getOrderId());
		paymentRequestDTO.setAmount(consumerDTO.getOrderRequestDTO().getAmount());

		System.out.println("Hello1");
		if (OrderStatus.ORDER_CREATED.equals(consumerDTO.getOrderStatus())) {

			System.out.println("Hello2");
			UserBalance userBalance = userBalanceRepo.findById(consumerDTO.getOrderRequestDTO().getUserId()).get();

			if (userBalance.getAmount() >= consumerDTO.getOrderRequestDTO().getAmount()) {

				Integer userAccountBalance = userBalance.getAmount();
				Integer orderPrice = consumerDTO.getOrderRequestDTO().getAmount();

				userBalance.setAmount(userAccountBalance - orderPrice);

				userBalanceRepo.save(userBalance); // updating amount in userBalance tbl

				PaymentEvent paymentEvent = new PaymentEvent();

				paymentEvent.setPaymentRequestDTO(paymentRequestDTO);
				paymentEvent.setPaymentStatus(PaymentStatus.PAYMENT_COMPLETED);

				UserTransaction userTransactionSave = userTransactionRepo
						.save(new UserTransaction(paymentEvent.getPaymentRequestDTO().getOrderId(),
								paymentEvent.getPaymentRequestDTO().getUserId(),
								paymentEvent.getPaymentRequestDTO().getAmount()));

				kafkaTemplet.send("payment-event", paymentEvent);

			} else {

				PaymentEvent paymentEvent = new PaymentEvent();

				paymentEvent.setPaymentRequestDTO(paymentRequestDTO);

				paymentEvent.setPaymentStatus(PaymentStatus.PAYMENT_FAILED);

				kafkaTemplet.send("payment-event", paymentEvent);
			}

		} else {

			PaymentEvent paymentEvent = new PaymentEvent();

			paymentEvent.setPaymentRequestDTO(paymentRequestDTO);

			paymentEvent.setPaymentStatus(PaymentStatus.PAYMENT_FAILED);

			kafkaTemplet.send("payment-event", paymentEvent);
		}

	}

}
