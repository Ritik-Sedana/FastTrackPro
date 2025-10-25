package com.spring.customerservice.service;

import com.spring.customerservice.LocationStreamService;
import com.spring.customerservice.model.LocationUpdate;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LocationConsumer {
    private final LocationStreamService streamService;

    @KafkaListener(topics = "delivery-locations", groupId = "customer-group")
    public void consume(LocationUpdate update) {
        streamService.sendUpdate(update);
    }
}