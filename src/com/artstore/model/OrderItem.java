package com.artstore.model;

public class OrderItem {
	public OrderItem() {
		super();
	}
	public OrderItem(Artwork artwork, int quantity) {
		super();
		this.artwork = artwork;
		this.quantity = quantity;
		this.price = artwork.getPrice();
		this.subtotal = this.price*quantity;
	}
	private Artwork artwork;
	private int quantity;
	private double price;
	private double subtotal;
	public Artwork getArtwork() {
		return artwork;
	}
	public int getQuantity() {
		return quantity;
	}
	public double getPrice() {
		return price;
	}
	public double getSubtotal() {
		return subtotal;
	}
	public void setArtwork(Artwork artwork) {
		this.artwork = artwork;
		this.price = artwork.getPrice();
		this.subtotal = this.price*quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
		this.subtotal = this.price*quantity;
	}
	@Override
	public String toString() {
		return "OrderItem [artwork=" + artwork + ", quantity=" + quantity + ", price=" + price + ", subtotal="
				+ subtotal + "]";
	}
}
