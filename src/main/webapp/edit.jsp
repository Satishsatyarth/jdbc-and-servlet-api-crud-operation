
<%@page import="com.jspider.jdbc_and_servlet_api_crud_operation.dao.UserDao"%>
<%@page import="com.jspider.jdbc_and_servlet_api_crud_operation.dto.User"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
		int id=Integer.parseInt(request.getParameter("id"));
	    User user=new UserDao().getUserByIdDao(id);
	    HttpSession httpsession = request.getSession();
	    Object object = httpsession.getAttribute("userSession");
	    if(object!=null){
	%>

	<form action="userEdit" method="get">
	
		<label>USERID:</label><br>
		<input type="text" name="id" value="<%=user.getId()%>" readonly="readonly"><br>
		<label>USERNAME:</label><br>
		<input type="text"  name="username" value="<%=user.getName()%>"><br>
		
		<label>USEREMAIL:</label><br>
		<input type="text"  name="email" value="<%=user.getEmail()%>"><br>
		
		<label>USERPASSWORD:</label><br>
		<input type="password" name="password" value="<%=user.getPassword()%>"><br>
		
		<label>USERPHONE:</label><br>
		<input type="tel"  name="phone" value="<%=user.getPhone()%>"><br>
		
		<input type="submit" value="UPDATE">
	
	</form>
	<%}else { %>
	<% 
	    response.getWriter().write("<html><body><h5 style='color:red'>please login your session</h5></body></html>");
		request.getRequestDispatcher("Login.jsp").include(request,response);
	 %>
	 <% } %>
</body>
</html>