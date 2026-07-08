package com.artstore.main;

import java.sql.Connection;
import java.sql.SQLException;

import com.artstore.util.DBConnection;
import com.artstore.util.ValidateUtil;

public class TestConnection {

    public static void main(String[] args) {

        try {
            Connection connection = DBConnection.getConnection();
            System.out.println(ValidateUtil.isValidPhone("9876543210"));
            System.out.println(ValidateUtil.isValidPhone("5876543210"));
            System.out.println(ValidateUtil.isValidPhone("987654321"));
            System.out.println(ValidateUtil.isValidPhone("98765432101"));
            if (connection != null) {
                System.out.println("Database Connected Successfully.");
                connection.close();
            }

        } catch (SQLException e) {
            System.out.println("Database Connection Failed.");
            e.printStackTrace();
        }
    }
}