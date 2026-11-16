<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title> Registration Page</title>
</head>
<body bgcolor="#ADD8E6">

<h2> <marquee> Registration Success!! </marquee></h2>
	
<% 	
	String name = (String) session.getAttribute("uname");
	String company = (String) session.getAttribute("ucompany");
%>
	
	<h2>Hey <%= name %>, Welcome to <%= company %>!</h2>
	

</body>
</html>