package com.jspider.jdbc_and_servlet_api_crud_operation.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.mysql.cj.jdbc.Driver;

public class JdbcConnection {
	public static Connection getJdbcConnection() {
		
		try {
		// Step-1  Register the Driver
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			
		// Step-2 Create Connection
			String url = "jdbc:mysql://127.0.0.1:3306/jdbc-a10";
			String username = "root";
			String password= "Mysql";
			
			return DriverManager.getConnection(url,username,password);
			
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
		
	}
}
