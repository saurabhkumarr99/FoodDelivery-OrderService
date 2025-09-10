package com.fooddelivery.orderservice.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class MenuItems {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	private Integer menuId;
	private String menuName;
	private Integer quantity;
	private Long amount;

	@ManyToOne
	@JoinColumn(name = "order_id")
	@JsonBackReference
	private Orders order;

	public MenuItems() {
		super();
		// TODO Auto-generated constructor stub
	}

	public MenuItems(Integer id, Integer menuId, String menuName, Integer quantity, Long amount, Orders order) {
		super();
		this.id = id;
		this.menuId = menuId;
		this.menuName = menuName;
		this.quantity = quantity;
		this.amount = amount;
		this.order = order;
	}

	public MenuItems(Menu menu) {
		this.menuId = menu.getMenuId();
		this.menuName = menu.getMenuName();
		this.amount = menu.getAmount();
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getMenuId() {
		return menuId;
	}

	public void setMenuId(Integer menuId) {
		this.menuId = menuId;
	}

	public String getMenuName() {
		return menuName;
	}

	public void setMenuName(String menuName) {
		this.menuName = menuName;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Long getAmount() {
		return amount;
	}

	public void setAmount(Long amount) {
		this.amount = amount;
	}

	public Orders getOrder() {
		return order;
	}

	public void setOrder(Orders order) {
		this.order = order;
	}

	@Override
	public String toString() {
		return "MenuItems [id=" + id + ", menuId=" + menuId + ", menuName=" + menuName + ", quantity=" + quantity
				+ ", amount=" + amount + ", order=" + order + "]";
	}

}
