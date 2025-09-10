package com.fooddelivery.orderservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Menu {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int menuId;

	private String menuName;
	private String menuDescription;
	private long amount;

	public Menu() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Menu(int menuId, String menuName, String menuDescription, long amount) {
		super();
		this.menuId = menuId;
		this.menuName = menuName;
		this.menuDescription = menuDescription;
		this.amount = amount;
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

	public String getMenuDescription() {
		return menuDescription;
	}

	public void setMenuDescription(String menuDescription) {
		this.menuDescription = menuDescription;
	}

	public long getAmount() {
		return amount;
	}

	public void setAmount(long amount) {
		this.amount = amount;
	}

	@Override
	public String toString() {
		return "Menu [menuId=" + menuId + ", menuName=" + menuName + ", menuDescription=" + menuDescription
				+ ", amount=" + amount + "]";
	}

}
