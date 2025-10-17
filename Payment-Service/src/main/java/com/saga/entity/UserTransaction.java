package com.saga.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class UserTransaction {

	@Id
	private Integer orderId;
	private Integer userId;
	private Integer amount;
	
}
