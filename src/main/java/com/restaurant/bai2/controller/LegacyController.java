package com.restaurant.bai2.controller;

import com.restaurant.bai2.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller("legacyControllerBai1")
public class LegacyController {
    private OrderService orderService;

    @Autowired
    public LegacyController(OrderService orderService){
        this.orderService = orderService;
    }

    @GetMapping("/bai1/order")
    @ResponseBody
    public String getAllOrder(){
        return orderService.getAllOrders();
    }

    @GetMapping("/bai1/orders/id")
    @ResponseBody
    public String getOrderById(String id){
        return orderService.getOrderById(id);
    }

    @PostMapping("/bai1/orders")
    @ResponseBody
    public String addOrder(){
        return orderService.addOrder();
    }
}
