package com.saga.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.saga.entity.UserTransaction;

@Repository
public interface UserTransactionRepo extends JpaRepository<UserTransaction, Integer> {

	
}
