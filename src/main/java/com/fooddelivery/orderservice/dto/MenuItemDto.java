package com.fooddelivery.orderservice.dto;

import java.util.ArrayList;
import java.util.List;

import com.fooddelivery.orderservice.model.Menu;
import com.fooddelivery.orderservice.model.MenuItems;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class MenuItemDto {

	@NotNull(message = "MenuId cannot be null")
	@Min(value = 1, message = "Menu Id must be greater than 0")
	private int menuId;

	private String menuName;

	@Min(value = 1, message = "Quantity must be at least 1")
	private int quantity;

	private long amount;

	public MenuItemDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public MenuItemDto(
			@NotNull(message = "MenuId cannot be null") @Min(value = 1, message = "Menu Id must be greater than 0") int menuId,
			String menuName, @Min(value = 1, message = "Quantity must be at least 1") int quantity, long amount) {
		super();
		this.menuId = menuId;
		this.menuName = menuName;
		this.quantity = quantity;
		this.amount = amount;
	}

	public MenuItemDto(MenuItems menuItems) {
		this.menuId = menuItems.getMenuId();
		this.menuName = menuItems.getMenuName();
		this.amount = menuItems.getAmount();
		this.quantity = menuItems.getQuantity();
	}

	public List<MenuItemDto> getMenuItemsDto(List<MenuItems> menuItems) {

		List<MenuItemDto> menuItemDtos = new ArrayList<>();

		for (MenuItems menuItems2 : menuItems) {
			MenuItemDto menuItemDto = new MenuItemDto(menuItems2);
			menuItemDtos.add(menuItemDto);
		}

		return menuItemDtos;
	}

	public int getMenuId() {
		return menuId;
	}

	public void setMenuId(int menuId) {
		this.menuId = menuId;
	}

	public String getMenuName() {
		return menuName;
	}

	public void setMenuName(String menuName) {
		this.menuName = menuName;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public long getAmount() {
		return amount;
	}

	public void setAmount(long amount) {
		this.amount = amount;
	}

	@Override
	public String toString() {
		return "MenuItemDto [menuId=" + menuId + ", menuName=" + menuName + ", quantity=" + quantity + ", amount="
				+ amount + "]";
	}

}
