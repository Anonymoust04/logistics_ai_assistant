package com.example.logistics_ai_assistant.entities;

import java.time.LocalDateTime;
import java.util.UUID;

import com.example.logistics_ai_assistant.enums.TransportType;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Transport {
    
    private UUID transportID; 
    
    private TransportType transportType;

    private String registrationNumber;

    private LocalDateTime registrationDate;

    private LocalDateTime lastMaintainanceDate; 

}
