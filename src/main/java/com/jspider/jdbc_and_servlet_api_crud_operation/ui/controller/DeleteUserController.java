package com.jspider.jdbc_and_servlet_api_crud_operation.ui.controller;

import java.io.IOException;

import com.jspider.jdbc_and_servlet_api_crud_operation.dao.UserDao;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpSession;

@WebServlet(value = "/delete")
public class DeleteUserController extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession httpSession = req.getSession();
		Object object = httpSession.getAttribute("userSession");
		int id = Integer.parseInt(req.getParameter("id"));
        UserDao userDao = new UserDao();
            boolean b=userDao.deleteUserByIdDao(id);
			if(b && object!=null){
                System.out.println("delete user id is = "+id);
			    req.getRequestDispatcher("display.jsp").forward(req, resp);
			   
            }else{
            		resp.getWriter().write("<html><body><h2>Login again your Session is Expired</h2></body></html>");
            		req.getRequestDispatcher("Login.jsp").include(req, resp);
            }
	}
	
	
}