<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"   isELIgnored="false"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Item List</title>
</head>
<body>

<h2>Item List</h2>

<a href="${pageContext.request.contextPath}/item/add">
    Add New Item
</a>

<br><br>

<table border="1" cellpadding="10">
    <tr>
        <th>ID</th>
        <th>Category</th>
        <th>Name</th>
        <th>Rate</th>
        <th>Quantity</th>
        <th>Actions</th>
    </tr>

    <c:forEach var="item" items="${itemList}">
        <tr>
            <td>${item.id}</td>
            <td>${item.category}</td>
            <td>${item.name}</td>
            <td>${item.rate}</td>
            <td>${item.qty}</td>
            <td>
                <a href="${pageContext.request.contextPath}/item/edit/${item.id}">
                    Edit
                </a>
                |
                <a href="${pageContext.request.contextPath}/item/delete/${item.id}"
                   onclick="return confirm('Are you sure you want to delete?');">
                    Delete
                </a>
            </td>
        </tr>
    </c:forEach>

</table>

</body>
</html>
