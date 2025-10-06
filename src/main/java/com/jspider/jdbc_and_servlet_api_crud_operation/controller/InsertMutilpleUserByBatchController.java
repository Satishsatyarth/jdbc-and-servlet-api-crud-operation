package com.jspider.jdbc_and_servlet_api_crud_operation.controller;

import java.util.*;
import java.util.Arrays;

import com.jspider.jdbc_and_servlet_api_crud_operation.dao.UserDao;
import com.jspider.jdbc_and_servlet_api_crud_operation.dto.User;

public class InsertMutilpleUserByBatchController {
	public static void main(String[] args) {
		
		User user1 = new User();
		User user2 = new User();
		User user3 = new User();
		
		user1.setId(104);
		user1.setName("mohan");
		user1.setEmail("mohan@123gmail.com");
		user1.setPhone(870458107l);
		user1.setPassword("mohan@123");
		
		user2.setId(105);
		user2.setName("sohan");
		user2.setEmail("sohan@gmail.com");
		user2.setPhone(8579951140l);
		user2.setPassword("sohan@13");
		
		user3.setId(106);
		user3.setName("john");
		user3.setEmail("john@gmail.com");
		user3.setPhone(9748993853l);
		user3.setPassword("john@123");
		
		List<User> users = new ArrayList<User>(Arrays.asList(user1,user2,user3));
		List<User> users2 = new UserDao().saveMultipleUserdao(users);
		
		if(users2 != null) {
			System.out.println("Data Inserted");
		}else{
			System.out.println("Something went Wrong");
		}
	}
}
