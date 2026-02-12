package com.wipro.food.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.List;

import com.wipro.food.bean.FoodOrderBean;
import com.wipro.food.util.DBUtil;

public class FoodOrderDAO {


// INSERT RECORD
public String createRecord(FoodOrderBean bean)
{

String status = "FAIL";

try
{

Connection con =
DBUtil.getDBConnection();

String sql =
"INSERT INTO FOODORDER_TB VALUES (?, ?, ?, ?, ?, ?, ?)";

PreparedStatement ps =
con.prepareStatement(sql);

ps.setString(1, bean.getOrderId());
ps.setString(2, bean.getCustomerName());
ps.setString(3, bean.getFoodItem());

java.sql.Date sqlDate =
new java.sql.Date(bean.getOrderDate().getTime());

ps.setDate(4, sqlDate);

ps.setInt(5, bean.getQuantity());
ps.setDouble(6, bean.getPrice());
ps.setString(7, bean.getRemarks());

int result =
ps.executeUpdate();

if(result > 0)
{
status = bean.getOrderId();
}

}
catch(Exception e)
{
e.printStackTrace();
}

return status;

}


// GENERATE ORDER ID
public String generateOrderID(String customerName,
java.util.Date orderDate)
{

String id = "";

try
{

SimpleDateFormat sdf =
new SimpleDateFormat("yyyyMMdd");

String datePart =
sdf.format(orderDate);

String namePart =
customerName.substring(0,2).toUpperCase();

Connection con =
DBUtil.getDBConnection();

Statement st =
con.createStatement();

ResultSet rs =
st.executeQuery(
"SELECT FOODORDER_SEQ.NEXTVAL FROM dual");

if(rs.next())
{
id =
datePart + namePart + rs.getInt(1);
}

}
catch(Exception e)
{
e.printStackTrace();
}

return id;

}


// CHECK RECORD EXISTS
public boolean recordExists(String customerName,
java.util.Date orderDate)
{

boolean exists = false;

try
{

Connection con =
DBUtil.getDBConnection();

String sql =
"SELECT * FROM FOODORDER_TB WHERE CUSTOMERNAME=? AND ORDER_DATE=?";

PreparedStatement ps =
con.prepareStatement(sql);

ps.setString(1, customerName);

java.sql.Date sqlDate =
new java.sql.Date(orderDate.getTime());

ps.setDate(2, sqlDate);

ResultSet rs =
ps.executeQuery();

if(rs.next())
{
exists = true;
}

}
catch(Exception e)
{
e.printStackTrace();
}

return exists;

}


// FETCH SINGLE RECORD
public FoodOrderBean fetchRecord(String customerName,
java.util.Date orderDate)
{

FoodOrderBean bean = null;

try
{

Connection con =
DBUtil.getDBConnection();

String sql =
"SELECT * FROM FOODORDER_TB WHERE CUSTOMERNAME=? AND ORDER_DATE=?";

PreparedStatement ps =
con.prepareStatement(sql);

ps.setString(1, customerName);

java.sql.Date sqlDate =
new java.sql.Date(orderDate.getTime());

ps.setDate(2, sqlDate);

ResultSet rs =
ps.executeQuery();

if(rs.next())
{

bean =
new FoodOrderBean();

bean.setOrderId(rs.getString("ORDERID"));
bean.setCustomerName(rs.getString("CUSTOMERNAME"));
bean.setFoodItem(rs.getString("FOODITEM"));
bean.setOrderDate(rs.getDate("ORDER_DATE"));
bean.setQuantity(rs.getInt("QUANTITY"));
bean.setPrice(rs.getDouble("PRICE"));
bean.setRemarks(rs.getString("REMARKS"));

}

}
catch(Exception e)
{
e.printStackTrace();
}

return bean;

}


// FETCH ALL RECORDS
public List<FoodOrderBean> fetchAllRecords()
{

List<FoodOrderBean> list =
new ArrayList<>();

try
{

Connection con =
DBUtil.getDBConnection();

String sql =
"SELECT * FROM FOODORDER_TB";

PreparedStatement ps =
con.prepareStatement(sql);

ResultSet rs =
ps.executeQuery();

while(rs.next())
{

FoodOrderBean bean =
new FoodOrderBean();

bean.setOrderId(rs.getString("ORDERID"));
bean.setCustomerName(rs.getString("CUSTOMERNAME"));
bean.setFoodItem(rs.getString("FOODITEM"));
bean.setOrderDate(rs.getDate("ORDER_DATE"));
bean.setQuantity(rs.getInt("QUANTITY"));
bean.setPrice(rs.getDouble("PRICE"));
bean.setRemarks(rs.getString("REMARKS"));

list.add(bean);

}

}
catch(Exception e)
{
e.printStackTrace();
}

return list;

}

}
