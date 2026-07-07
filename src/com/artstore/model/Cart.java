package com.artstore.model;

import java.util.ArrayList;
import java.util.List;

public class Cart {
	private List<CartItem>items = new ArrayList<>();

	public List<CartItem> getItems() {
		return items;
	}

	public void setItems(List<CartItem> items) {
		this.items = items;
	}

	@Override
	public String toString() {
		return "Cart [items=" + items + "]";
	}
}
