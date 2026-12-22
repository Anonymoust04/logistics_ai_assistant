package com.example.logistics_ai_assistant.entities;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Address {
    private UUID addressId;

    private String addressType;

    private String unit;

    private String building;

    private int streetNumber;
    
    private String street;

    private String postcode;

    private String countryCode;

    private float latitude;

    private float longitude;
}
