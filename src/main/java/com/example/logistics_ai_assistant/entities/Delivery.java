package com.example.logistics_ai_assistant.entities;

import java.time.LocalDateTime;
import java.util.UUID;

import com.example.logistics_ai_assistant.enums.DeliveryStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Delivery {
    
    private UUID deliveryId;

    private UUID parcelSerialId;

    private int legNumber;

    private UUID transportId;

    private UUID driverStaffId;

    private DeliveryStatus status;

    private UUID originAddressId;

    private UUID destinationAddressId;

    private LocalDateTime departureTime; 

    private LocalDateTime expectedArrivalTime; 

    private LocalDateTime actualArrivalTime; 
    
}
