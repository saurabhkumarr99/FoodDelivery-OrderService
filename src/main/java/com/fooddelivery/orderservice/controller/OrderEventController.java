package com.fooddelivery.orderservice.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fooddelivery.orderservice.dto.OrderRequestDto;
import com.fooddelivery.orderservice.dto.OrderResponseDto;
import com.fooddelivery.orderservice.exception.CustomerNotFoundException;
import com.fooddelivery.orderservice.exception.MenuNotFoundException;
import com.fooddelivery.orderservice.exception.OrderNotFoundException;
import com.fooddelivery.orderservice.model.Orders;
import com.fooddelivery.orderservice.service.OrderProducerService;
import com.fooddelivery.orderservice.service.OrderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/orderService")
public class OrderEventController {

	@Autowired
	OrderProducerService orderProducerService;

	@Autowired
	OrderService orderService;

	/**
	 * @author Saurabh Rai
	 * @apiNote It accepts orders
	 * @param orderRequestDto
	 * @param bindingResult
	 * @return
	 */
	@PostMapping("/placeOrder")
	public ResponseEntity<?> palceOrder(@Valid @RequestBody OrderRequestDto orderRequestDto,
			BindingResult bindingResult) {

		// Validation happen
		if (bindingResult.hasErrors()) {
			Map<String, String> errors = new HashMap<>();
			for (FieldError error : bindingResult.getFieldErrors()) {
				errors.put(error.getField(), error.getDefaultMessage());
			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
		}

		OrderResponseDto orderResponseDto = null;
		try {
			orderResponseDto = orderProducerService.placeOrder(orderRequestDto);
		} catch (CustomerNotFoundException | MenuNotFoundException e) {
			return ResponseEntity.badRequest().body(Map.of("message", e.getLocalizedMessage()));
		}

		return ResponseEntity.status(HttpStatus.OK).body(orderResponseDto);

	}

	/**
	 * @author Saurabh Rai
	 * @apiNote Get All Orders
	 * @return
	 */
	@GetMapping("/getAllOrder")
	public ResponseEntity<List<Orders>> getAllOrders() {
		return ResponseEntity.status(HttpStatus.OK).body(orderService.getAllOrder());
	}

	/**
	 * @author Saurabh Rai
	 * @apiNote Get All Orders with Pagination
	 */
	@GetMapping("/getAllOrderPaginated")
	public ResponseEntity<Page<Orders>> getAllOrdersPaginated(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size) {

		return ResponseEntity.status(HttpStatus.OK).body(orderService.getPaginatedOrders(page, size));
	}

	/**
	 * @author Saurabh Rai
	 * @apiNote Get order status
	 * @param orderId
	 * @return
	 */
	@GetMapping("/getOrderStatus/{orderId}")
	public ResponseEntity<?> getOrderStatus(@PathVariable("orderId") int orderId) {
		Orders orders = null;
		try {
			orders = orderService.getOrderById(orderId);
		} catch (OrderNotFoundException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", e.getLocalizedMessage()));
		}

		return ResponseEntity.status(HttpStatus.OK).body(orders);
	}

	/**
	 * @author Saurabh Rai
	 * @apiNote Update order status
	 * @param orders
	 * @return
	 */
	@PutMapping("/updateOrderStatus")
	public ResponseEntity<?> updateOrderStatus(@RequestBody Orders orders) {

		if (orders.getOrderId() == null || orders.getOrderStatus() == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(Map.of("message", "Order ID & STATUS should not be null"));
		}
		Orders orders2 = null;
		try {
			orders2 = orderService.updateOrderStatus(orders.getOrderId(), orders.getOrderStatus());
		} catch (OrderNotFoundException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", e.getLocalizedMessage()));
		}

		return ResponseEntity.status(HttpStatus.OK).body(orders2);
	}
}
