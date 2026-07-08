package com.artstore.model;

import java.time.LocalDateTime;
import java.util.List;

import com.artstore.enums.OrderStatus;

public class Order {
	public Order() {
		super();
	}
	public Order(User customer, List<OrderItem> items, double totalAmount, OrderStatus status,
			LocalDateTime orderDate) {
		super();
		this.customer = customer;
		this.items = items;
		this.totalAmount = totalAmount;
		this.status = status;
		this.orderDate = orderDate;
	}
	public Order(int orderId, User customer, List<OrderItem> items, double totalAmount, OrderStatus status,
			LocalDateTime orderDate) {
		super();
		this.orderId = orderId;
		this.customer = customer;
		this.items = items;
		this.totalAmount = totalAmount;
		this.status = status;
		this.orderDate = orderDate;
	}
	private int orderId;
	private User customer; //taking userid as int would give userid but will need seperate efforts to find name with user object we can get all information
	private List<OrderItem> items;
	private double totalAmount;
	private OrderStatus status;
	private LocalDateTime orderDate;
	public int getOrderId() {
		return orderId;
	}
	public User getCustomer() {
		return customer;
	}
	public List<OrderItem> getItems() {
		return items;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public OrderStatus getStatus() {
		return status;
	}
	public LocalDateTime getOrderDate() {
		return orderDate;
	}
	public void setCustomer(User customer) {
		this.customer = customer;
	}
	public void setItems(List<OrderItem> items) {
		this.items = items;
	}
	public void setStatus(OrderStatus status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", customer=" + customer + ", items=" + items + ", totalAmount="
				+ totalAmount + ", status=" + status + ", orderDate=" + orderDate + "]";
	}
	
}
