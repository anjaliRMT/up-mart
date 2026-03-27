package com.microservices.orders.Controller;


import com.microservices.orders.FeignClient.UserClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private UserClient userClient;

    @GetMapping
    public String placeOrder() {
        return "Order placed + " + userClient.getUsers();
    }
}