package com.spring.deliveryservice.controller;

import com.spring.deliveryservice.model.LocationUpdate;
import com.spring.deliveryservice.service.LocationProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/delivery")
@RequiredArgsConstructor
public class DeliveryController {
    private final LocationProducer producer;

    @PostMapping("/location")
    public ResponseEntity<?> updateLocation(@RequestBody LocationUpdate update) {
        producer.send(update);
        return new ResponseEntity<>(Map.of("Response" , "Location sent for order " + update.getOrderId()), HttpStatus.OK);
    }
}
