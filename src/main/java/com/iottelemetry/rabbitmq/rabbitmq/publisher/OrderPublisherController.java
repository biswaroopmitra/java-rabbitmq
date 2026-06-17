package com.iottelemetry.rabbitmq.rabbitmq.publisher;

import com.iottelemetry.rabbitmq.dtos.Order;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderPublisherController {

    public OrderPublisherService orderPublisherService;

    public OrderPublisherController(OrderPublisherService orderPublisherService) {
        this.orderPublisherService = orderPublisherService;
    }

    @PostMapping("/create/{restaurant}")
    public String createOrder(@RequestBody Order orderRequest, @PathVariable  String restaurant){
        return orderPublisherService.createOrder(orderRequest, restaurant);
    }
}
