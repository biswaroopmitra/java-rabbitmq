package com.iottelemetry.rabbitmq.rabbitmq.consumer;

import com.iottelemetry.rabbitmq.dtos.OrderStatus;
import com.iottelemetry.rabbitmq.rabbitmq.MessagingConstants;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class ConsumerService {

    @RabbitListener(queues = MessagingConstants.QUEUE)
    public void consumeFromRabbitMQQueue(OrderStatus orderStatus){
        System.out.println("Order received" + orderStatus.getOrder().getOrderId());
    }
}
