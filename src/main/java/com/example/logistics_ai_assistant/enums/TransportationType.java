package com.example.logistics_ai_assistant.enums;

import java.util.NoSuchElementException;

public enum TransportationType {
    VAN, 
    TRUCK, 
    CARGO_PLANE, 
    CARGO_SHIP;

    public static TransportationType convertFromStr(String val){
        switch (val){
            case "VAN" -> {
                return VAN;
            }
            case "TRUCK" -> {
                return TRUCK;
            }
            case "CARGO_PLANE" -> {
                return CARGO_PLANE;
            }
            case "CARGO_SHIP" -> {
                return CARGO_SHIP;
            }
            default -> throw new NoSuchElementException();
        }
    }
}
