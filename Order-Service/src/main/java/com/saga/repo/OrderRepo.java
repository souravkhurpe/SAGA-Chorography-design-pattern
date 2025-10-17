package com.saga.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.saga.entity.PurchaseOrder;

@Repository
public interface OrderRepo extends JpaRepository<PurchaseOrder, Integer> {

}
