package com.jspider.jdbc_and_servlet_api_crud_operation.ui.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.jspider.jdbc_and_servlet_api_crud_operation.dao.UserDao;
import com.jspider.jdbc_and_servlet_api_crud_operation.dto.User;

import jakarta.servlet.*;


public class InsertUserController implements Servlet {

	@Override
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public ServletConfig getServletConfig() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		res.setContentType("text/html");
		
		int id = Integer.parseInt(req.getParameter("id"));
		System.out.println("id is "+id);
		
		String username = req.getParameter("username");
		System.out.println("Username is "+username);
		
		String email = req.getParameter("email");
		System.out.println("Email is : "+email);
		
		String password =req.getParameter("password");
		System.out.println("Password is "+password);
		
		long phone = Long.parseLong(req.getParameter("phone"));
		System.out.println("Phone is :"+phone);
		
		User user = new User();
		user.setId(id);
		user.setName(username);
		user.setEmail(email);
		user.setPassword(password);
		user.setPhone(phone);
		
		System.out.println(user);
		
		PrintWriter printWriter = res.getWriter();
//		printWriter.write("<html><body><h3>"+id+"</h3></body></html>");
		
		UserDao userDao = new UserDao();
		User user2 = userDao.saveUserDao(user);
		PrintWriter pw = res.getWriter();
		
		if(user2!=null) {
			System.out.println("Registered");
			pw.write("<h1>"+"Registered with id : "+id+"</h1>");
			RequestDispatcher dispatcher = req.getRequestDispatcher("Login.jsp");
			dispatcher.include(req, res);
		}
		else {
			System.out.println("Not registered");
			pw.write("<h1 style='color:red;'>"+"Not registered"+"<h1>");
			RequestDispatcher dispatcher = req.getRequestDispatcher("Login.jsp");
			dispatcher.include(req, res);
		}
		
		
		
	}
	@Override
	public String getServletInfo() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void destroy() {
		// TODO Auto-generated method stub
		
	}

}
