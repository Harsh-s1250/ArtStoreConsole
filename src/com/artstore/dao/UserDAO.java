package com.artstore.dao;

import java.util.List;

import com.artstore.model.User;

public interface UserDAO {
	boolean saveUser(User user);
	User getUserByEmail(String email);
	boolean emailExists(String email);
	boolean updateUser(User user);
	List<User> getAllCustomers();
}
