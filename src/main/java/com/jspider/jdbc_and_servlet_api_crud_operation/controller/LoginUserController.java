package com.jspider.jdbc_and_servlet_api_crud_operation.controller;

import com.jspider.jdbc_and_servlet_api_crud_operation.dao.UserDao;
import com.jspider.jdbc_and_servlet_api_crud_operation.dto.User;

public class LoginUserController {
	public static void main(String[] args) {
		
		UserDao userDao = new UserDao();
		User user = userDao.getUserByEmailDao("yadav@gmail.com");
		
		String userPass ="yadav@123";
		
		if(user!=null) {
			if(user.getPassword().equals(userPass)) {
				System.out.println("User logged in Succesfully!!!!!!");
			}else {
				System.out.println("Password id Wrong");
			}
		}else {
			System.out.println("Email is wrong");
		}
	}
}
