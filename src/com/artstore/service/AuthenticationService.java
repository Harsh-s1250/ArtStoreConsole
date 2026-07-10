package com.artstore.service;

import com.artstore.dao.UserDAO;
import com.artstore.daoimpl.UserDAOImpl;
import com.artstore.model.User;
import com.artstore.util.PasswordUtil;
import com.artstore.util.SessionManager;
import com.artstore.util.ValidateUtil;

public class AuthenticationService {
	private UserDAO userDAO;
	
	public AuthenticationService() {
		userDAO = new UserDAOImpl();
	}
}
