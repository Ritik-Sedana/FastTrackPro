package com.spring.customerservice.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LocationUpdate {
    private String orderId;
    private String deliveryBoyId;
    private double latitude;
    private double longitude;
}
