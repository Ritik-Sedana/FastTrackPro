package com.spring.deliveryservice.service;

import com.spring.deliveryservice.model.LocationUpdate;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LocationProducer {
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private static final String TOPIC = "delivery-locations";

    public void send(LocationUpdate update) {
        kafkaTemplate.send(TOPIC, update.getOrderId(), update);
    }
}