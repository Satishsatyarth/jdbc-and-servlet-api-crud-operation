package com.jspider.jdbc_and_servlet_api_crud_operation.controller;

import java.util.Scanner;

import com.jspider.jdbc_and_servlet_api_crud_operation.dao.UserDao;
import com.jspider.jdbc_and_servlet_api_crud_operation.dto.User;

public class UserInsertController {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		UserDao dao = new UserDao();
		
		User user = new User();
		
		System.out.println("Enter id");
		int id = sc.nextInt();
		
		sc.nextLine();
		
		System.out.println("Enter name");
		String name = sc.nextLine();
		
		System.out.println("Enter email");
		String email = sc.nextLine();
		
		System.out.println("Enter password");
		String password = sc.nextLine();
		
		System.out.println("Enter phone");
		Long phone = sc.nextLong();
		
		user.setId(id);
		user.setName(name);
		user.setEmail(email);
		user.setPassword(password);
		user.setPhone(phone);
		
		
		User user2 = dao.saveUserDao(user);
		
		if(user2!=null) {
			System.out.println("Data stored to Database");
		}
		else
		{
			System.out.println("Something went wrong");
			
		}	
	}
}
