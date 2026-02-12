<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
<title>Add Food Order</title>
</head>
<body>

<h2>Add Food Order</h2>

<form action="MainServlet" method="post">

<input type="hidden" name="operation" value="newRecord">

<table>

<tr>
<td>Customer Name:</td>
<td><input type="text" name="customerName" required></td>
</tr>

<tr>
<td>Food Item:</td>
<td><input type="text" name="foodItem" required></td>
</tr>

<tr>
<td>Order Date:</td>
<td><input type="date" name="orderDate" required></td>
</tr>

<tr>
<td>Quantity:</td>
<td><input type="number" name="quantity" required></td>
</tr>

<tr>
<td>Price:</td>
<td><input type="number" step="0.01" name="price" required></td>
</tr>

<tr>
<td>Remarks:</td>
<td><input type="text" name="remarks"></td>
</tr>

<tr>
<td></td>
<td><input type="submit" value="Add Order"></td>
</tr>

</table>

</form>

<br>

<a href="menu.html">Back to Menu</a>

</body>
</html>
