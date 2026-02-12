package com.wipro.food.service;

import java.util.Date;
import java.util.List;

import com.wipro.food.bean.FoodOrderBean;
import com.wipro.food.dao.FoodOrderDAO;

public class Administrator {

    FoodOrderDAO dao = new FoodOrderDAO();

    // ADD RECORD
    public String addRecord(FoodOrderBean bean)
    {

        if(bean == null ||
           bean.getCustomerName() == null ||
           bean.getOrderDate() == null)
        {
            return "INVALID INPUT";
        }

        if(bean.getCustomerName().length() < 2)
        {
            return "INVALID CUSTOMER NAME";
        }

        if(bean.getQuantity() < 1 ||
           bean.getPrice() <= 0)
        {
            return "INVALID ORDER DETAILS";
        }

        // generate order ID
        String id =
        dao.generateOrderID(
        bean.getCustomerName(),
        bean.getOrderDate());

        bean.setOrderId(id);

        // insert into database
        return dao.createRecord(bean);

    }


    // VIEW SINGLE RECORD
    public FoodOrderBean viewRecord(String name, Date date)
    {

        return dao.fetchRecord(name, date);

    }


    // VIEW ALL RECORDS
    public List<FoodOrderBean> viewAllRecords()
    {

        return dao.fetchAllRecords();

    }

}


