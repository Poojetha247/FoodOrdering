<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
<title>View Food Order</title>
</head>
<body>

<h2>View Food Order</h2>

<form action="MainServlet" method="post">

<input type="hidden" name="operation" value="viewRecord">

<table>

<tr>
<td>Customer Name:</td>
<td><input type="text" name="customerName" required></td>
</tr>

<tr>
<td>Order Date:</td>
<td><input type="date" name="orderDate" required></td>
</tr>

<tr>
<td></td>
<td><input type="submit" value="View Order"></td>
</tr>

</table>

</form>

<br>

<a href="menu.html">Back to Menu</a>

</body>
</html>

