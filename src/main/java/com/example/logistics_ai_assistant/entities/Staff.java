package com.example.logistics_ai_assistant.entities;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Staff {
    
    private UUID staffId;

    private String name; 

    private String email;

    private String phone; 

    private UUID hubId; 

    private String role;
    
}
