package com.artstore.daoimpl;

import java.util.ArrayList;
import java.util.List;

import com.artstore.dao.UserDAO;
import com.artstore.enums.UserRole;
import com.artstore.model.User;
import com.artstore.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAOImpl implements UserDAO{

	@Override
	public boolean saveUser(User user) {
		// TODO Auto-generated method stub
		String sql = "insert into users (name, email, password, phone, role) values (?, ?, ?, ?, ?)";
		try(
			Connection connection = DBConnection.getConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
		){
			preparedStatement.setString(1, user.getName());
			preparedStatement.setString(2, user.getEmail());
			preparedStatement.setString(3, user.getPassword());
			preparedStatement.setString(4, user.getPhone());
			preparedStatement.setString(5, user.getRole().name());
			
			int rowsAffected = preparedStatement.executeUpdate();
			
			return rowsAffected > 0;
			
		}catch(SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public User getUserByEmail(String email) {
		// TODO Auto-generated method stub
		String sql = "select * from users where email = ?";
		try(
			Connection connection = DBConnection.getConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
		){
			preparedStatement.setString(1, email);
			ResultSet resultSet = preparedStatement.executeQuery();
			
			if(resultSet.next()) {
				return new User(
	                    resultSet.getInt("user_id"),
	                    resultSet.getString("name"),
	                    resultSet.getString("email"),
	                    resultSet.getString("password"),
	                    resultSet.getString("phone"),
	                    UserRole.valueOf(resultSet.getString("role")),
	                    resultSet.getTimestamp("created_at").toLocalDateTime(),
	                    resultSet.getTimestamp("updated_at").toLocalDateTime()
	            );
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public boolean emailExists(String email) {
		// TODO Auto-generated method stub
		String sql = "select * from users where email = ?";
		try (
			Connection connection = DBConnection.getConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
//				//PreparedStatement is an interface, so it cannot be instantiated directly.
//				The JDBC driver creates and returns its implementation through connection.prepareStatement().
				
				//try (...) is only for resource declarations (objects that implement AutoCloseable).
		){
			preparedStatement.setString(1, email);
			ResultSet resultSet = preparedStatement.executeQuery();
			return resultSet.next();
		} catch (SQLException e){
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean updateUser(User user) {
		// TODO Auto-generated method stub
		String sql = "update users set name = ?, phone = ? where user_id = ?";
		try(
			Connection connection = DBConnection.getConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
		){
			preparedStatement.setString(1, user.getName());
			preparedStatement.setString(2, user.getPhone());
			preparedStatement.setInt(3, user.getUserId());
			int rowsAffected = preparedStatement.executeUpdate();
			return rowsAffected > 0;
		}catch(SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public List<User> getAllCustomers() {
		// TODO Auto-generated method stub
		List<User> customers = new ArrayList<>();
		String sql = "select * from users where role = ?";
		try(
				Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
			){
				preparedStatement.setString(1, UserRole.CUSTOMER.name());
				    ResultSet resultSet = preparedStatement.executeQuery();
		            while (resultSet.next()) {
		                User user = new User(
		                        resultSet.getInt("user_id"),
		                        resultSet.getString("name"),
		                        resultSet.getString("email"),
		                        resultSet.getString("password"),
		                        resultSet.getString("phone"),
		                        UserRole.valueOf(resultSet.getString("role")),
		                        resultSet.getTimestamp("created_at").toLocalDateTime(),
		                        resultSet.getTimestamp("updated_at").toLocalDateTime()
		                );
		                customers.add(user);
		            }
			}catch(SQLException e) {
				e.printStackTrace();
			}
		return customers;
	}

}
