package com.jspider.jdbc_and_servlet_api_crud_operation.controller;


import java.sql.*;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.jspider.jdbc_and_servlet_api_crud_operation.connection.JdbcConnection;
import com.jspider.jdbc_and_servlet_api_crud_operation.dto.User;

public class InsertMultipleUserController {
	public static void main(String[] args) {
		
		Connection connection =JdbcConnection.getJdbcConnection();
		User user1 = new User();
		User user2 = new User();
		User user3 = new User();
		
		user1.setId(1);
		user1.setName("Nitish");
		user1.setEmail("nitish@123gmail.com");
		user1.setPhone(8709221107l);
		user1.setPassword("nitish@123");
		
		user2.setId(2);
		user2.setName("sagar");
		user2.setEmail("sagar@gmail.com");
		user2.setPhone(8579951129l);
		user2.setPassword("sagar@123");
		
		user3.setId(3);
		user3.setName("sourabh");
		user3.setEmail("sourabh@gmail.com");
		user3.setPhone(9798993853l);
		user3.setPassword("sourabh@123");
		
      String inserUserQuery = "insert into user(id,name,email,password,phone) values(?,?,?,?,?)";
		
		try {
			PreparedStatement ps = connection.prepareStatement(inserUserQuery);
			ps.setInt(1, user1.getId());
			ps.setString(2,user1.getName());
			ps.setString(3, user1.getEmail());
			ps.setString(4, user1.getPassword());
			ps.setLong(5, user1.getPhone());
			ps.addBatch();
			
			ps.setInt(1, user2.getId());
			ps.setString(2,user2.getName());
			ps.setString(3, user2.getEmail());
			ps.setString(4, user2.getPassword());
			ps.setLong(5, user2.getPhone());
			ps.addBatch();
			
			ps.setInt(1, user3.getId());
			ps.setString(2,user3.getName());
			ps.setString(3, user3.getEmail());
			ps.setString(4, user3.getPassword());
			ps.setLong(5, user3.getPhone());
			ps.addBatch();
			
			int[] a = ps.executeBatch();
			 System.out.println(a.length>=0?"user added sucessfully":"user is not added");
			
		} catch (SQLException e) {
			
			e.printStackTrace();
			System.out.println(e.getMessage());
		}
	}

}
