package com.jspider.jdbc_and_servlet_api_crud_operation.ui.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.jspider.jdbc_and_servlet_api_crud_operation.dao.UserDao;
import com.jspider.jdbc_and_servlet_api_crud_operation.dto.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(value = "/LoginUser")
public class LoginController extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession httpSession = req.getSession();
		
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		
		User user = new UserDao().getUserByEmailDao(email);
		
		PrintWriter printWriter = resp.getWriter();
		
		if(user != null && password.equals(user.getPassword())) {
			httpSession.setAttribute("userSession", email);
			httpSession.setMaxInactiveInterval(60);
			req.getRequestDispatcher("display.jsp").forward(req, resp);
			
		}else {
			System.out.println("Email or password is Incorrect");
			printWriter.write("<html><body><h3 style='color:red'>Check With your credential</h3></body></html>");
			req.getRequestDispatcher("Login.jsp").include(req, resp);
		}
	}
	
}
