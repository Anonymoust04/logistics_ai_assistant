package com.example.logistics_ai_assistant.enums;

import java.util.NoSuchElementException;

public enum DeliveryStatus {
    WAITING, 
    TRANSPORTING, 
    ARRIVED, 
    FAILED, 
    POSTPONED;

    public static DeliveryStatus convertFromStr(String val){
        switch (val){
            case "WAITING" -> {
                return WAITING;
            }
            case "TRANSPORTING" -> {
                return TRANSPORTING;
            }
            case "ARRIVED" -> {
                return ARRIVED;
            }
            case "FAILED" -> {
                return FAILED;
            }
            case "POSTPONED" -> {
                return POSTPONED;
            }
            default -> throw new NoSuchElementException();
        }
    }
}
