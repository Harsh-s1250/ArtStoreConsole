package com.artstore.model;

import java.time.LocalDateTime;

import com.artstore.enums.ArtworkStatus;

public class Artwork {
	public Artwork() {
		super();
	}
	public Artwork(String title, String category, double price, int quantity, String description,
			ArtworkStatus status) {
		super();
		this.title = title;
		this.category = category;
		this.price = price;
		this.quantity = quantity;
		this.description = description;
		this.status = status;
	}
	public Artwork(int artworkId, String title, String category, double price, int quantity, String description,
			ArtworkStatus status, LocalDateTime createdAt, LocalDateTime updatedAt) {
		super();
		this.artworkId = artworkId;
		this.title = title;
		this.category = category;
		this.price = price;
		this.quantity = quantity;
		this.description = description;
		this.status = status;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}
	private int artworkId;
	private String title;
	private String category;
	private double price;
	private int quantity;
	private String description;
	private ArtworkStatus status;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	public int getArtworkId() {
		return artworkId;
	}
	public String getTitle() {
		return title;
	}
	public String getCategory() {
		return category;
	}
	public double getPrice() {
		return price;
	}
	public int getQuantity() {
		return quantity;
	}
	public String getDescription() {
		return description;
	}
	public ArtworkStatus getStatus() {
		return status;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public void setStatus(ArtworkStatus status) {
		this.status = ArtworkStatus.AVAILABLE;
	}
	@Override
	public String toString() {
		return "Artwork [artworkId=" + artworkId + ", title=" + title + ", category=" + category + ", price=" + price
				+ ", quantity=" + quantity + ", description=" + description + ", status=" + status + ", createdAt="
				+ createdAt + ", updatedAt=" + updatedAt + "]";
	}
	
	
}
