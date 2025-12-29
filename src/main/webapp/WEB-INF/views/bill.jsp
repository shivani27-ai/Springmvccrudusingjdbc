<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>    
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>!!! Order Items Bills !!!</title>
</head>
<body>
<h2>-----Welcome to CDAC Billing System -----</h2>
<h2>Your Order Details</h2>
<table>
<tr>
<td>ItemID</td>
<td>Category</td>
<td>ItemName</td>
<td>Quantity</td>
<td>Rate</td>
<td>Price</td>
</tr>
<c:forEach items="${items}" var="item">
<tr>
<td>${item.id }</td>
<td>${item.category}</td>
<td>${item.name }</td>
<td>${item.qty }</td>
<td>${item.rate }</td>
<td>${item.qty*item.rate }</td>
<td><a href='searchitem/${item.id }'>Edit</a>|
<a href='delitem/${item.id }'>Delete</a>
</tr>
</c:forEach>

</table>


</body>
</html>