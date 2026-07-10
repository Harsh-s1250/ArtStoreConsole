package com.artstore.util;

import com.artstore.model.Cart;
import com.artstore.model.User;

public class SessionManager {
	private static User currentUser;
	private static Cart cart;
	private static boolean loggedIn;
	
	private SessionManager() {

	}
	
	public static void login(User user) {
		currentUser = user;
		cart = new Cart();
		loggedIn = true;
	}
	public static void logout() {
		currentUser = null;
		cart = null;
		loggedIn = false;
	}
	
	public static User getCurrentUser() {
		return currentUser;
	}
	public static Cart getCart() {
		return cart;
	}
	public static boolean isLoggedIn() {
		return loggedIn;
	}
}
