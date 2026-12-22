package com.example.logistics_ai_assistant.enums;

import java.util.NoSuchElementException;

public enum HubType {
    AIRPORT, 
    PORT, 
    OFFICE, 
    SORTING_CENTRE;

    public static HubType convertFromStr(String val){
        switch (val){
            case "AIRPORT" -> {
                return AIRPORT;
            }
            case "PORT" -> {
                return PORT;
            }
            case "OFFICE" -> {
                return OFFICE;
            }
            case "SORTING_CENTRE" -> {
                return SORTING_CENTRE;
            }
            default -> throw new NoSuchElementException();
        }
    }
}
