package com.fooddelivery.orderservice.dto;

import java.util.List;

import org.springframework.stereotype.Component;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Component
public class OrderRequestDto {

	@NotNull(message = "Customer Id cannot be null")
	@Min(value = 1, message = "Customer Id must be greater than 0")
	private int customerId;

	@NotNull(message = "Menu Item cannot be null")
	@Valid
	private List<MenuItemDto> menuItems;

	public OrderRequestDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public OrderRequestDto(
			@NotNull(message = "Customer Id cannot be null") @Min(value = 1, message = "Customer Id must be greater than 0") int customerId,
			@NotNull(message = "Menu Item cannot be null") @Valid List<MenuItemDto> menuItems) {
		super();
		this.customerId = customerId;
		this.menuItems = menuItems;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public List<MenuItemDto> getMenuItems() {
		return menuItems;
	}

	public void setMenuItems(List<MenuItemDto> menuItems) {
		this.menuItems = menuItems;
	}

	@Override
	public String toString() {
		return "OrderRequestDto [customerId=" + customerId + ", menuItems=" + menuItems + "]";
	}

}
