<%@ page import="java.util.List" %>
<%@ page import="com.wipro.food.bean.FoodOrderBean" %>

<!DOCTYPE html>
<html>
<head>
<title>All Food Orders</title>
</head>
<body>

<h2>All Food Orders</h2>

<%
List<FoodOrderBean> list =
(List<FoodOrderBean>)request.getAttribute("list");

if(list == null || list.size() == 0)
{
%>

<h3>No records available!</h3>

<%
}
else
{
%>

<table border="1">

<tr>
<th>ID</th>
<th>Name</th>
<th>Food</th>
<th>Date</th>
<th>Quantity</th>
<th>Price</th>
<th>Remarks</th>
</tr>

<%
for(FoodOrderBean bean : list)
{
%>

<tr>
<td><%=bean.getOrderId()%></td>
<td><%=bean.getCustomerName()%></td>
<td><%=bean.getFoodItem()%></td>
<td><%=bean.getOrderDate()%></td>
<td><%=bean.getQuantity()%></td>
<td><%=bean.getPrice()%></td>
<td><%=bean.getRemarks()%></td>
</tr>

<%
}
%>

</table>

<%
}
%>

<br>

<a href="menu.html">Back to Menu</a>

</body>
</html>
