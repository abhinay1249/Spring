<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>JSP Page</title>
</head>

<body>

<h2> Welcome to JSP </h2>

<!-- Directive Tag -->

<%@ page import="java.util.Date" %>

<!-- Declaration Tag -->

<%!

	int number = 10;

%>

<!-- Scriptlet Tag -->

<%

	String user_name = request.getParameter("uname");
	String user_company = request.getParameter("ucompany");
	
	Date date = new Date();

%>

<!-- Expression Tag -->

<h2> Hello <%= user_name%>, Welcome to <%= user_company %></h2>
<%= date %>

</body>
</html>