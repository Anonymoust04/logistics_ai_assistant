package com.example.logistics_ai_assistant.entities;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Coordinates {
    
    private UUID transportId; 

    private LocalDateTime recordedAt;

    private float latitude;

    private float longtitude;
    
}
