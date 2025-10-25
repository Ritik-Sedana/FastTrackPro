package com.spring.customerservice;

import com.spring.customerservice.model.LocationUpdate;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class LocationStreamService {
    private final ConcurrentHashMap<String, SseEmitter> emitters = new ConcurrentHashMap<>();

    public SseEmitter subscribe(String orderId) {
        SseEmitter emitter = new SseEmitter(Long.MAX_VALUE);
        emitters.put(orderId, emitter);
        return emitter;
    }

    public void sendUpdate(LocationUpdate update) {
        SseEmitter emitter = emitters.get(update.getOrderId());
        if (emitter != null) {
            try {
                emitter.send(update);
            } catch (IOException e) {
                emitter.complete();
                emitters.remove(update.getOrderId());
            }
        }
    }
}
