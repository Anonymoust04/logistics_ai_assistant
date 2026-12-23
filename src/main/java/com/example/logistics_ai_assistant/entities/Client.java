package com.example.logistics_ai_assistant.entities;

import java.util.UUID;

import com.example.logistics_ai_assistant.enums.ClientType;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Client {
    
    private UUID client_id;

    private ClientType clientType;

    private String name;

    private String contactName;

    private String email; 

    private String phone;

    private UUID addressId;

}
