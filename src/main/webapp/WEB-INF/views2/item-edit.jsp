<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"  isELIgnored="false"%>

<!DOCTYPE html>
<html>
<head>
    <title>Edit Item</title>
</head>
<body>

<h2>Edit Item</h2>

<form action="${pageContext.request.contextPath}/item/update" method="post">

    <!-- Hidden ID -->
    <input type="hidden" name="id" value="${item.id}" />

    Category:
    <input type="text" name="category" value="${item.category}" required />
    <br><br>

    Name:
    <input type="text" name="name" value="${item.name}" required />
    <br><br>

    Rate:
    <input type="number" name="rate" value="${item.rate}" required />
    <br><br>

    Quantity:
    <input type="number" name="qty" value="${item.qty}" required />
    <br><br>

    <input type="submit" value="Update Item" />

</form>

<br>

<a href="${pageContext.request.contextPath}/item/list">
    Back to Item List
</a>

</body>
</html>
