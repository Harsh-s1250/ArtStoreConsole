package com.artstore.model;

public class CartItem {
	public CartItem() {
		super();
	}
	public CartItem(Artwork artwork, int quantity) {
		super();
		this.artwork = artwork;
		this.quantity = quantity;
		this.subtotal = artwork.getPrice()*quantity;
	}
	private Artwork artwork;
	private int quantity;
	private double subtotal;
	public Artwork getArtwork() {
		return artwork;
	}
	public void setArtwork(Artwork artwork) {
		this.artwork = artwork;
		this.subtotal = artwork.getPrice() * quantity;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
		this.subtotal = artwork.getPrice() * quantity;
	}
	public double getSubtotal() {
		return subtotal;
	}
	@Override
	public String toString() {
		return "CartItem [artwork=" + artwork + ", quantity=" + quantity + ", subtotal=" + subtotal + "]";
	}
	
}
