package com.artstore.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	private static final String url = "jdbc:mysql://localhost:3306/artstore_db";
	private static final String username = "root";
	private static final String password = "Harshad@1250";
	
	private DBConnection() {
		//it prevents object creation because it is not a real world object
	}
	
	public static Connection getConnection() throws SQLException{
		return DriverManager.getConnection(url, username, password);
	}
	
	//DriverManager is jdbc class that manages database drivers and establishes connection bet java application and database
}
