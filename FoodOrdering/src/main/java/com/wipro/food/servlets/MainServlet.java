package com.wipro.food.servlets;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.wipro.food.bean.FoodOrderBean;
import com.wipro.food.service.Administrator;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

protected void doPost(HttpServletRequest req,
HttpServletResponse resp)
throws ServletException, IOException {

try {

String operation =
req.getParameter("operation");

Administrator admin =
new Administrator();


// ADD RECORD
if(operation.equals("newRecord"))
{

FoodOrderBean bean =
new FoodOrderBean();

bean.setCustomerName(
req.getParameter("customerName"));

bean.setFoodItem(
req.getParameter("foodItem"));

SimpleDateFormat sdf =
new SimpleDateFormat("yyyy-MM-dd");

Date date =
sdf.parse(
req.getParameter("orderDate"));

bean.setOrderDate(date);

bean.setQuantity(
Integer.parseInt(
req.getParameter("quantity")));

bean.setPrice(
Double.parseDouble(
req.getParameter("price")));

bean.setRemarks(
req.getParameter("remarks"));

String result =
admin.addRecord(bean);

if(result.equals("FAIL") ||
result.equals("INVALID INPUT") ||
result.equals("INVALID CUSTOMER NAME") ||
result.equals("INVALID ORDER DETAILS"))
{
resp.sendRedirect("error.html");
}
else
{
resp.sendRedirect("success.html");
}

}


// VIEW SINGLE RECORD
else if(operation.equals("viewRecord"))
{

String name =
req.getParameter("customerName");

SimpleDateFormat sdf =
new SimpleDateFormat("yyyy-MM-dd");

Date date =
sdf.parse(
req.getParameter("orderDate"));

FoodOrderBean bean =
admin.viewRecord(name, date);

req.setAttribute("order", bean);

RequestDispatcher rd =
req.getRequestDispatcher("displayFoodOrder.jsp");

rd.forward(req, resp);

}


// VIEW ALL RECORDS
else if(operation.equals("viewAllRecords"))
{

List<FoodOrderBean> list =
admin.viewAllRecords();

req.setAttribute("list", list);

RequestDispatcher rd =
req.getRequestDispatcher("displayAllFoodOrders.jsp");

rd.forward(req, resp);

}

}
catch(Exception e)
{
e.printStackTrace();
resp.sendRedirect("error.html");
}

}

}


