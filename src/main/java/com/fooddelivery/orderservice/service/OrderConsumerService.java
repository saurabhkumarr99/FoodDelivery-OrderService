package com.fooddelivery.orderservice.service;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fooddelivery.orderservice.exception.OrderNotFoundException;
import com.fooddelivery.orderservice.messaging.OrderQueue;
import com.fooddelivery.orderservice.model.Orders;
import com.fooddelivery.orderservice.util.TimeUtility;

import jakarta.annotation.PostConstruct;

@Service
public class OrderConsumerService {

	private static final Logger logger = LoggerFactory.getLogger(OrderConsumerService.class);

	@Autowired
	private OrderQueue orderQueue;

	@Autowired
	OrderService orderService;

	// Thread pool for async order processing
	private final ExecutorService executor = Executors.newFixedThreadPool(5);

	@PostConstruct
	public void startConsumer() {
		Thread consumerThread = new Thread(() -> {
			while (true) {
				Orders order = orderQueue.consume();
				if (order != null) {
					// Submit each order to be processed asynchronously
					executor.submit(() -> processOrder(order));
				}
			}
		});
		consumerThread.setDaemon(true);
		consumerThread.start();
	}

	// Process order asynchronously
	private void processOrder(Orders order) {
		logger.info("Processing order : " + order.getOrderId() + " at time : " + TimeUtility.getCurrentTimestamp());

		try {
			// Simulate processing time (8 seconds)
			Thread.sleep(8000);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			logger.error("Order processing interrupted: " + order.getOrderId(), e);
			return;
		}

		try {
			orderService.updateOrderStatus(order.getOrderId(), "Processed");
		} catch (OrderNotFoundException e) {
			// TODO Auto-generated catch block
			logger.error(e.getLocalizedMessage());
		}
		logger.info("Order processed successfully : " + order.getOrderId() + " at time : "
				+ TimeUtility.getCurrentTimestamp());
	}
}