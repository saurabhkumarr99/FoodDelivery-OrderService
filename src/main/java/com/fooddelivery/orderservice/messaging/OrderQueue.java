package com.fooddelivery.orderservice.messaging;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.fooddelivery.orderservice.model.Orders;

@Component
public class OrderQueue {

	private static final Logger logger = LoggerFactory.getLogger(OrderQueue.class);
	
    private final BlockingQueue<Orders> queue = new LinkedBlockingQueue<>();

    public void produce(Orders order) {
        try {
            queue.put(order); 
            logger.info("Produced Order: " + order.getOrderId());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public Orders consume() {
        try {
            return queue.take(); // blocks until an order is available
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        }
    }
}