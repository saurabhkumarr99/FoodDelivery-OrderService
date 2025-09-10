package com.fooddelivery.orderservice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fooddelivery.orderservice.model.Orders;

public interface OrdersRepository extends JpaRepository<Orders, Integer> {

	// get order by id
	Optional<Orders> findOrderByOrderId(Integer orderId);
}
