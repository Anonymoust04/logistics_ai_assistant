package com.example.logistics_ai_assistant.entities;

import java.util.Date;
import java.util.UUID;

import com.example.logistics_ai_assistant.enums.DelayReason;
import com.example.logistics_ai_assistant.enums.EventType;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class TrackingEvent {
    
    private UUID eventId;
    
    private UUID parcelSerialId;

    private UUID deliveryId;

    private UUID hubId;

    private EventType eventType; 

    private Date eventTimestamp;

    private DelayReason delayReason; 

}
