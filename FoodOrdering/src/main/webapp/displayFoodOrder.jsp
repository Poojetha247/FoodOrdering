<%@ page import="com.wipro.food.bean.FoodOrderBean" %>

<!DOCTYPE html>
<html>
<head>
<title>Display Food Order</title>
</head>
<body>

<h2>Food Order Details</h2>

<%
FoodOrderBean bean =
(FoodOrderBean)request.getAttribute("order");

if(bean == null)
{
%>

<h3>No matching records exists! Please try again!</h3>

<%
}
else
{
%>

<table border="1">

<tr>
<td>Order ID</td>
<td><%=bean.getOrderId()%></td>
</tr>

<tr>
<td>Customer Name</td>
<td><%=bean.getCustomerName()%></td>
</tr>

<tr>
<td>Food Item</td>
<td><%=bean.getFoodItem()%></td>
</tr>

<tr>
<td>Order Date</td>
<td><%=bean.getOrderDate()%></td>
</tr>

<tr>
<td>Quantity</td>
<td><%=bean.getQuantity()%></td>
</tr>

<tr>
<td>Price</td>
<td><%=bean.getPrice()%></td>
</tr>

<tr>
<td>Remarks</td>
<td><%=bean.getRemarks()%></td>
</tr>

</table>

<%
}
%>

<br>

<a href="menu.html">Back to Menu</a>

</body>
</html>

