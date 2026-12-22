package com.example.logistics_ai_assistant.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Country {

    private String countryCode; 

    private String countryName;

    private String region;
    
}
