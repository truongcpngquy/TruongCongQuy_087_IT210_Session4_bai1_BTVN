package com.restaurant.bai1.controller;

import com.restaurant.bai1.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bai1/orders")

public class LegacyController {

    private final OrderService orderService;



    public LegacyController(OrderService orderService){

        this.orderService = orderService;

    }


    @GetMapping
    public String getAllOrders() {

        return orderService.getAllOrders();

    }



    @GetMapping("/{id}")
    public String getOrderById(@PathVariable Long id) {

        return orderService.getOrderById(id);

    }

}