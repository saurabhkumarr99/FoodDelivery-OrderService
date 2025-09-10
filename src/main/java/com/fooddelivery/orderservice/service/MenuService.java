package com.fooddelivery.orderservice.service;

import java.awt.MenuItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fooddelivery.orderservice.dto.MenuItemDto;
import com.fooddelivery.orderservice.exception.MenuNotFoundException;
import com.fooddelivery.orderservice.model.Menu;
import com.fooddelivery.orderservice.model.MenuItems;
import com.fooddelivery.orderservice.repository.MenuRepository;

@Service
public class MenuService {

	@Autowired
	MenuRepository menuRepository;

	private static final Logger logger = LoggerFactory.getLogger(MenuService.class);

	public List<MenuItems> getMenuDetails(List<MenuItemDto> menuItems) throws MenuNotFoundException {

		List<MenuItems> menuDetails = new ArrayList<>();
		for (MenuItemDto menuItemDto : menuItems) {
			Optional<Menu> menu = menuRepository.findMenuByMenuId(menuItemDto.getMenuId());
			if (!menu.isPresent()) {
				logger.error("Menu Not found with Id : " + menuItemDto.getMenuId());
				throw new MenuNotFoundException("Menu Not found with Id : " + menuItemDto.getMenuId());
			}

			// Add menu details into items
			MenuItems menuItems2 = new MenuItems(menu.get());
			menuItems2.setQuantity(menuItemDto.getQuantity());
			menuDetails.add(menuItems2);
		}

		return menuDetails;

	}
}
