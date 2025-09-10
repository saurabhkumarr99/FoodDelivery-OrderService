package com.fooddelivery.orderservice.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fooddelivery.orderservice.dto.MenuItemDto;
import com.fooddelivery.orderservice.util.TimeUtility;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Orders {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer orderId;

	private Integer customerId;
	private String customerName;
	private Integer totalItems;
	private Long totalAmount;
	private String orderTime;
	private String orderStatus;

	@OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JsonManagedReference
	private List<MenuItems> menuItems;

	public Orders() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Orders(Integer orderId, Integer customerId, String customerName, Integer totalItems, Long totalAmount,
			String orderTime, String orderStatus, List<MenuItems> menuItems) {
		super();
		this.orderId = orderId;
		this.customerId = customerId;
		this.customerName = customerName;
		this.totalItems = totalItems;
		this.totalAmount = totalAmount;
		this.orderTime = orderTime;
		this.orderStatus = orderStatus;
		this.menuItems = menuItems;
	}

	public Orders(Customer customer, long amount) {
		this.customerId = customer.getCustomerId();
		this.customerName = customer.getCustomerName();
		this.totalAmount = amount;
		this.orderTime = TimeUtility.getCurrentTimestamp();
		this.orderStatus = "Accepted";
	}

	public Integer getOrderId() {
		return orderId;
	}

	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
	}

	public Integer getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public Integer getTotalItems() {
		return totalItems;
	}

	public void setTotalItems(Integer totalItems) {
		this.totalItems = totalItems;
	}

	public Long getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Long totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getOrderTime() {
		return orderTime;
	}

	public void setOrderTime(String orderTime) {
		this.orderTime = orderTime;
	}

	public String getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}

	public List<MenuItems> getMenuItems() {
		return menuItems;
	}

	public void setMenuItems(List<MenuItems> menuItems) {
		this.menuItems = menuItems;
	}

	@Override
	public String toString() {
		return "Orders [orderId=" + orderId + ", customerId=" + customerId + ", customerName=" + customerName
				+ ", totalItems=" + totalItems + ", totalAmount=" + totalAmount + ", orderTime=" + orderTime
				+ ", orderStatus=" + orderStatus +"]";
	}

}