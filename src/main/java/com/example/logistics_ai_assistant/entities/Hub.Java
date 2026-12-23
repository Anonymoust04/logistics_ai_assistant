package com.example.logistics_ai_assistant.entities;

import java.util.UUID;

import com.example.logistics_ai_assistant.enums.HubType;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Hub {
    
    private UUID hubId;

    private String name;

    private String email;

    private String phone;

    private HubType HubType;

    private UUID addressId; 

    private String unlocode; 
    
}
