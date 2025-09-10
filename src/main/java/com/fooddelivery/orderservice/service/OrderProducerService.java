package com.fooddelivery.orderservice.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fooddelivery.orderservice.dto.OrderRequestDto;
import com.fooddelivery.orderservice.dto.OrderResponseDto;
import com.fooddelivery.orderservice.exception.CustomerNotFoundException;
import com.fooddelivery.orderservice.exception.MenuNotFoundException;
import com.fooddelivery.orderservice.messaging.OrderQueue;
import com.fooddelivery.orderservice.model.Customer;
import com.fooddelivery.orderservice.model.MenuItems;
import com.fooddelivery.orderservice.model.Orders;
import com.fooddelivery.orderservice.repository.CustomerRepository;

@Service
public class OrderProducerService {

	private static final Logger logger = LoggerFactory.getLogger(OrderProducerService.class);

	@Autowired
	CustomerRepository customerRepository;

	@Autowired
	MenuService menuService;

	@Autowired
	OrderService orderService;

	@Autowired
	OrderQueue orderQueue;

	/**
	 * @author Saurabh Rai
	 * @apiNote Validate and places order
	 * @param orderRequestDto
	 * @return
	 * @throws CustomerNotFoundException
	 * @throws MenuNotFoundException
	 */
	public OrderResponseDto placeOrder(OrderRequestDto orderRequestDto)
			throws CustomerNotFoundException, MenuNotFoundException {

		// Check Customer exist
		Optional<Customer> customer = customerRepository.findCustomerByCustomerId(orderRequestDto.getCustomerId());
		if (!customer.isPresent()) {
			throw new CustomerNotFoundException("Customer Not Found with ID : " + orderRequestDto.getCustomerId());
		}

		// Check Menu exist
		List<MenuItems> menuItems = menuService.getMenuDetails(orderRequestDto.getMenuItems());

		// Calculate amount
		long amount = 0;
		for (MenuItems menuItem : menuItems) {
			amount = amount + (menuItem.getAmount() * menuItem.getQuantity());
		}

		// Save order
		Orders orders = orderService.saveOrder(customer.get(), menuItems, amount);

		logger.info("Order placed : " + orders);

		// Produce into queue
		orderQueue.produce(orders);

		OrderResponseDto orderResponseDto = new OrderResponseDto(orders);

		return orderResponseDto;
	}
}
