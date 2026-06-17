package com.iottelemetry.rabbitmq.rabbitmq.publisher;

import com.iottelemetry.rabbitmq.dtos.Order;
import com.iottelemetry.rabbitmq.dtos.OrderStatus;
import com.iottelemetry.rabbitmq.rabbitmq.MessagingConstants;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.UUID;

@Service
public class OrderPublisherService {

    public RabbitTemplate template;

    public OrderPublisherService(RabbitTemplate template) {
        this.template = template;
    }

    public String createOrder(Order orderRequest, String restaurant){
        orderRequest.setOrderId(UUID.randomUUID().toString());
        OrderStatus orderStatus = new OrderStatus(orderRequest, "In progress", "Order placed successfully with "+restaurant);
        template.convertAndSend(MessagingConstants.EXCHANGE, MessagingConstants.ROUTING_KEY, orderStatus);
        return "Order ID: "+orderRequest.getOrderId()+" successful.";
    }

}
