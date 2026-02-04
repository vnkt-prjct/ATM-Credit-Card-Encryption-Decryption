package com.security.card.service;

import org.springframework.stereotype.Service;

@Service
public class MaskingService {

    public String maskPan(String pan) {
        if (pan.length() < 8) {
            throw new IllegalArgumentException("Invalid PAN");
        }
        return pan.substring(0, 4) + " **** **** " + pan.substring(pan.length() - 4);
    }
}
