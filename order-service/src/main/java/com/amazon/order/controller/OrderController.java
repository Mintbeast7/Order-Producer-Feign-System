package com.amazon.order.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.amazon.order.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/{	OrderId}")
    public String placeOrder(@PathVariable Long OrderId) {

        return orderService.createOrder(OrderId);
    }
}