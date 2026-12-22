package com.example.logistics_ai_assistant.enums;

import java.util.NoSuchElementException;

public enum AddressType {
    HOME, 
    BUSINESS, 
    THIRD_PARTY_OFFICE, 
    HUB;

    public static AddressType convertFromStr(String val){
        switch (val){
            case "HOME" -> {
                return HOME;
            }
            case "BUSINESS" -> {
                return BUSINESS;
            }
            case "THIRD_PARTY_OFFICE" -> {
                return THIRD_PARTY_OFFICE;
            }
            case "HUB" -> {
                return HUB;
            }
            default -> throw new NoSuchElementException();
        }
    }
}
