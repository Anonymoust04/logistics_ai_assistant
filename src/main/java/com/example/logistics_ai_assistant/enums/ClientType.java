package com.example.logistics_ai_assistant.enums;

import java.util.NoSuchElementException;

public enum ClientType {
    PERSON, 
    BUSINESS;

    public static ClientType convertFromStr(String val){
        switch (val){
            case "PERSON" -> {
                return PERSON;
            }
            case "BUSINESS" -> {
                return BUSINESS;
            }
            default -> throw new NoSuchElementException();
        }
    }
}
