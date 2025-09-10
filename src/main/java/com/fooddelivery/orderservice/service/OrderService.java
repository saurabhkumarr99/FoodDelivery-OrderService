package com.fooddelivery.orderservice.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.fooddelivery.orderservice.exception.OrderNotFoundException;
import com.fooddelivery.orderservice.model.Customer;
import com.fooddelivery.orderservice.model.MenuItems;
import com.fooddelivery.orderservice.model.Orders;
import com.fooddelivery.orderservice.repository.OrdersRepository;

@Service
public class OrderService {

	private static final Logger logger = LoggerFactory.getLogger(OrderService.class);

	@Autowired
	OrdersRepository ordersRepository;

	/**
	 * @author Saurabh Rai
	 * @apiNote Save Order
	 * @param orders
	 * @return
	 */
	public Orders saveOrder(Customer customer, List<MenuItems> menuItems, long amount) {

		Orders orders = new Orders(customer, amount);
		for (MenuItems menuItem : menuItems) {
			menuItem.setOrder(orders);
		}
		orders.setMenuItems(menuItems);
		orders.setTotalItems(menuItems.size());
		return ordersRepository.save(orders);
	}

	/**
	 * @author Saurabh rai
	 * @apiNote Update order status
	 * @param orderId
	 * @param Status
	 */
	public Orders updateOrderStatus(int orderId, String Status) throws OrderNotFoundException {
		Optional<Orders> orders = ordersRepository.findOrderByOrderId(orderId);

		if (!orders.isPresent()) {
			logger.error("Order Not Found with id : " + orderId);
			throw new OrderNotFoundException("Order Not Found with id : " + orderId);
		}
		orders.get().setOrderStatus(Status);

		return ordersRepository.save(orders.get());
	}

	/**
	 * @author Saurabh rai
	 * @apiNote Get All order
	 * @return
	 */
	public List<Orders> getAllOrder() {
		return ordersRepository.findAll();
	}

	/**
	 * @author Saurabh rai
	 * @apiNote Get paginated order
	 * @param page
	 * @param size
	 * @return
	 */
	public Page<Orders> getPaginatedOrders(int page, int size) {
		Pageable pageable = PageRequest.of(page, size);
		return ordersRepository.findAll(pageable);
	}

	/**
	 * @author Saurabh Rai
	 * @apiNote Get order by id
	 * @param orderId
	 * @return
	 * @throws OrderNotFoundException
	 */
	public Orders getOrderById(int orderId) throws OrderNotFoundException {
		Optional<Orders> orders = ordersRepository.findOrderByOrderId(orderId);

		if (!orders.isPresent()) {
			throw new OrderNotFoundException("Order Not Found with id : " + orderId);
		}

		return orders.get();
	}

}
