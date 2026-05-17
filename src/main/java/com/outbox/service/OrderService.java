package com.outbox.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.outbox.entity.Order;
import com.outbox.entity.OutboxEvent;
import com.outbox.event.OrderEvent;
import com.outbox.repo.OrderRepo;
import com.outbox.repo.OutboxEventRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepo orderRepo;
    private final OutboxEventRepo outboxEventRepo;
    private final ObjectMapper objectMapper;

    @Transactional
    public Order createOrder(Order order) {
        Order save = orderRepo.save(order);
        OutboxEvent outboxEvent = new OutboxEvent();
        outboxEvent.setId(UUID.randomUUID().toString());
        outboxEvent.setEventKey(save.getId().toString());
        outboxEvent.setTopic("order-events");
        try {
            OrderEvent orderEvent = new OrderEvent();
            orderEvent.setEventId(outboxEvent.getId());
            orderEvent.setAmount(save.getAmount());
            orderEvent.setProductName(save.getProductName());
            orderEvent.setOrderId(save.getId());

            outboxEvent.setPayload(objectMapper.writeValueAsString(orderEvent));
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        outboxEventRepo.save(outboxEvent);
        return save;
    }
}
