package com.restaurant.bai2.repository;

import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {
    public String getAllOrders(){
        return "Danh scah don hang";
    }

    public String getOrderById(String id){
        return "Thong tin don hang "+id;
    }

    public String addOrders(){
        return "Them moi don hanh thanh cong";
    }
}

