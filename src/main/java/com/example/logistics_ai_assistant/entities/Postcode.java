package com.example.logistics_ai_assistant.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Postcode {

    private String postcode;

    private String countryCode; 

    private String area;

    private String city;

    private String district; 

    private String state;
    
}
