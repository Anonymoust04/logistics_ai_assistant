package com.example.logistics_ai_assistant.enums;

import java.util.NoSuchElementException;

public enum DelayReason {
    WEATHER, 
    CUSTOMS, 
    MECHANICAL, 
    ADDRESS_ISSUE, 
    OTHER;

    public static DelayReason convertFromStr(String val){
        switch (val){
            case "WEATHER" -> {
                return WEATHER;
            }
            case "CUSTOMS" -> {
                return CUSTOMS;
            }
            case "MECHANICAL" -> {
                return MECHANICAL;
            }
            case "ADDRESS_ISSUE" -> {
                return ADDRESS_ISSUE;
            }
            case "OTHER" -> {
                return OTHER;
            }
            default -> throw new NoSuchElementException();
        }
    }
}
