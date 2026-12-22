package com.example.logistics_ai_assistant.enums;

import java.util.NoSuchElementException;

public enum EventType {
    PICKED_UP, 
    ARRIVED_AT_HUB, 
    DEPARTED_HUB, 
    CUSTOMS_HOLD, 
    DELAYED, 
    OUT_FOR_DELIVERY, 
    DELIVERED, 
    DELIVERY_FAILED;

    public static EventType convertFromStr(String val){
        switch (val){
            case "PICKED_UP" -> {
                return PICKED_UP;
            }
            case "ARRIVED_AT_HUB" -> {
                return ARRIVED_AT_HUB;
            }
            case "DEPARTED_HUB" -> {
                return DEPARTED_HUB;
            }
            case "CUSTOMS_HOLD" -> {
                return CUSTOMS_HOLD;
            }
            case "DELAYED" -> {
                return DELAYED;
            }
            case "OUT_FOR_DELIVERY" -> {
                return OUT_FOR_DELIVERY;
            }
            case "DELIVERED" -> {
                return DELIVERED;
            }
            case "DELIVERY_FAILED" -> {
                return DELIVERY_FAILED;
            }
            default -> throw new NoSuchElementException();
        }
    }
}
