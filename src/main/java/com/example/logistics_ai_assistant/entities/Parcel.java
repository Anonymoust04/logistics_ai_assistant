package com.example.logistics_ai_assistant.entities;

import java.util.UUID;

import com.example.logistics_ai_assistant.enums.ServiceType;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Parcel {
    
    private UUID parcelSerialId;

    private UUID senderClientId;

    private UUID receiverClientID;

    private float weightKg; 

    private boolean fragile;

    private String contentsDescription; 

    private String declaredValue; 

    private ServiceType serviceType;
    
}
