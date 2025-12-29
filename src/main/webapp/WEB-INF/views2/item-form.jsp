<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"   isELIgnored="false"%>

<!DOCTYPE html>
<html>
<head>
    <title>Add Item</title>
</head>
<body>

<h2>Add New Item</h2>

<form action="${pageContext.request.contextPath}/item/save" method="post">

    Category:
    <input type="text" name="category" required />
    <br><br>

    Name:
    <input type="text" name="name" required />
    <br><br>

    Rate:
    <input type="number" name="rate" required />
    <br><br>

    Quantity:
    <input type="number" name="qty" required />
    <br><br>

    <input type="submit" value="Save Item" />

</form>

<br>

<a href="${pageContext.request.contextPath}/item/list">
    Back to Item List
</a>

</body>
</html>
