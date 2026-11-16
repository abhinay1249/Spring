<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title> Registration Page</title>
</head>
<body bgcolor="#ADD8E6">

	<h2> <marquee> Registration Failed! </marquee></h2>

	<%
		String name = (String) session.getAttribute("uname");
	%>
	
	<h2> Hey <%= name %>, Invalid Credentials.</h2>
	<h3> Please Register Again.</h3>
	
</body>
</html>