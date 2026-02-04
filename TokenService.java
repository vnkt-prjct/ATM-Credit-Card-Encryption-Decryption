package com.security.card.service;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class TokenService {

    public String generateToken() {
        return "TKN_" + UUID.randomUUID().toString().substring(0, 8);
    }
}
