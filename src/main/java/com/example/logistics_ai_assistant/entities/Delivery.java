package com.example.logistics_ai_assistant.entities;

import java.util.Date;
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

    private Date departureTime; 

    private Date expectedArrivalTime; 

    private Date actualArrivalTime; 
}
