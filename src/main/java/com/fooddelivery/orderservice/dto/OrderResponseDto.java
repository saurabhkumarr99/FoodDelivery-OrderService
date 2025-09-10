package com.fooddelivery.orderservice.dto;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fooddelivery.orderservice.model.Orders;
import com.fooddelivery.orderservice.util.TimeUtility;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class OrderResponseDto {

	private int orderId;
	private int customerId;
	private String customerName;
	private int totalItems;
	private List<MenuItemDto> menuItems;
	private long totalAmount;
	private String orderTime;
	private String orderStaus;
	private Map<String, String> message;

	public OrderResponseDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public OrderResponseDto(int orderId, int customerId, String customerName, int totalItems,
			List<MenuItemDto> menuItems, long totalAmount, String orderTime, String orderStaus,
			Map<String, String> message) {
		super();
		this.orderId = orderId;
		this.customerId = customerId;
		this.customerName = customerName;
		this.totalItems = totalItems;
		this.menuItems = menuItems;
		this.totalAmount = totalAmount;
		this.orderTime = orderTime;
		this.orderStaus = orderStaus;
		this.message = message;
	}

	public OrderResponseDto(Orders orders) {
		this.orderId = orders.getOrderId();
		this.customerId = orders.getCustomerId();
		this.customerName = orders.getCustomerName();
		this.totalItems = orders.getTotalItems();
		this.menuItems = new MenuItemDto().getMenuItemsDto(orders.getMenuItems());
		this.totalAmount = orders.getTotalAmount();
		this.orderTime = TimeUtility.getCurrentTimestamp();
		this.orderStaus = orders.getOrderStatus();
		this.message = null;
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public int getTotalItems() {
		return totalItems;
	}

	public void setTotalItems(int totalItems) {
		this.totalItems = totalItems;
	}

	public List<MenuItemDto> getMenuItems() {
		return menuItems;
	}

	public void setMenuItems(List<MenuItemDto> menuItems) {
		this.menuItems = menuItems;
	}

	public long getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(long totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getOrderTime() {
		return orderTime;
	}

	public void setOrderTime(String orderTime) {
		this.orderTime = orderTime;
	}

	public String getOrderStaus() {
		return orderStaus;
	}

	public void setOrderStaus(String orderStaus) {
		this.orderStaus = orderStaus;
	}

	public Map<String, String> getMessage() {
		return message;
	}

	public void setMessage(Map<String, String> message) {
		this.message = message;
	}

	@Override
	public String toString() {
		return "OrderResponseDto [orderId=" + orderId + ", customerId=" + customerId + ", customerName=" + customerName
				+ ", totalItems=" + totalItems + ", menuItems=" + menuItems + ", totalAmount=" + totalAmount
				+ ", orderTime=" + orderTime + ", orderStaus=" + orderStaus + ", message=" + message + "]";
	}

}
