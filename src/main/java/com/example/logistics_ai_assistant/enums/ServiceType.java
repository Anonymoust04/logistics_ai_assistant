package com.example.logistics_ai_assistant.enums;

import java.util.NoSuchElementException;

public enum ServiceType {
    EXPRESS, 
    STANDARD;

    public static ServiceType convertFromStr(String val){
        switch (val){
            case "EXPRESS" -> {
                return EXPRESS;
            }
            case "STANDARD" -> {
                return STANDARD;
            }
            default -> throw new NoSuchElementException();
        }
    }
}
