<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	
	<form action="userRegister " method="get">
		
		<label>UserId</label>
		<input type="text" placeholder="Enter user id" name="id"/>
		<br/><br/>
		
		<label>Username</label>
		<input type="text" placeholder="Enter username" name="username"/>
		<br/><br/>
		
		<label>Email</label>
		<input type="email" placeholder="Enter email" name="email"/>
		<br/><br/>
		
		<label>Password</label>
		<input type="text" placeholder="Enter password" name="password"/>
		<br/><br/>
		
		<label>Phone</label>
		<input type="tel" placeholder="Enter phone number" name="phone"/>
		<br/><br/>
		
		<input type="submit" value="REGISTER"/>
	</form>
	
</body>
</html>