<%@page import="java.time.LocalTime"%>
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
	for(int i=1;i<=10;i++)
	{%>
	
	<%-- <% System.out.println(i+" "); %> --%>
		<%-- <h1 style="color:red;"><%=i%></h1>	 --%>
		
		<% if(i%2==0){%>
			<h1 style="color:pink;"><%=i %></h1>
		<%}else {%>
			<h1 style="color:green;"><%=i %></h1>	
	<%}}%>
	
	
	<%!public LocalTime getCurrentTime(){
		
		return LocalTime.now();
	}%>
	
	
	<% LocalTime localTime =getCurrentTime(); %>
	<h1 style="color:blue;"><%=localTime %></h1>
	

</body>
</html>