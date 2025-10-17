package com.saga.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.saga.entity.UserBalance;

@Repository
public interface UserBalanceRepo extends JpaRepository<UserBalance, Integer> {

}
