package com.spring.customerservice.controller;


import com.spring.customerservice.LocationStreamService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {
    private final LocationStreamService streamService;

    @GetMapping("/track/{orderId}")
    public SseEmitter trackOrder(@PathVariable String orderId) {
        return streamService.subscribe(orderId);
    }
}