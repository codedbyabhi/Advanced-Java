<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<center>
	<%
		String name = request.getParameter("name");
		String id = request.getParameter("id");
		String price = request.getParameter("price");
		String quantity = request.getParameter("quantity");
		
		out.println("<center><h1>");
		out.println("<h1>Product Details</h1>");
		out.println("<p>Product Name : "+name+"</p>");
		out.println("<p>Product Id : "+id+"</p>");
		out.println("<p>Product price : "+price+"</p>");
		out.println("<p>Product Quantity : "+quantity+"</p>");
		
	%>
	</center>
</body>
</html>