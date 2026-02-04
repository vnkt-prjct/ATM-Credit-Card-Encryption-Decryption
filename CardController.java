package com.security.card.controller;

import com.security.card.model.CardData;
import com.security.card.repository.CardRepository;
import com.security.card.service.EncryptionService;
import com.security.card.service.MaskingService;
import com.security.card.service.TokenService;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/card")
public class CardController {

    private final EncryptionService encryptionService;
    private final TokenService tokenService;
    private final MaskingService maskingService;
    private final CardRepository repository;

    public CardController(EncryptionService encryptionService,
                          TokenService tokenService,
                          MaskingService maskingService,
                          CardRepository repository) {
        this.encryptionService = encryptionService;
        this.tokenService = tokenService;
        this.maskingService = maskingService;
        this.repository = repository;
    }

    // ------------------ ENCRYPT PAN ------------------
    @PostMapping("/encrypt")
    public Map<String, String> encrypt(@RequestBody Map<String, String> request) {

        String pan = request.get("pan");

        String token = tokenService.generateToken();
        String encryptedPan = encryptionService.encrypt(pan);
        String maskedPan = maskingService.maskPan(pan);

        CardData data = new CardData();
        data.setToken(token);
        data.setEncryptedPan(encryptedPan);
        data.setMaskedPan(maskedPan);

        repository.save(data);

        Map<String, String> response = new HashMap<>();
        response.put("token", token);
        response.put("maskedPan", maskedPan);

        return response;
    }

    // ------------------ DECRYPT PAN ------------------
    @PostMapping("/decrypt")
    public Map<String, String> decrypt(@RequestBody Map<String, String> request) {

        String token = request.get("token");

        CardData data = repository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Token not found"));

        String pan = encryptionService.decrypt(data.getEncryptedPan());

        Map<String, String> response = new HashMap<>();
        response.put("pan", pan);

        return response;
    }
}
