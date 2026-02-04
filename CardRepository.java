package com.security.card.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.security.card.model.CardData;

import java.util.Optional;

public interface CardRepository extends JpaRepository<CardData, Long> {
    Optional<CardData> findByToken(String token);
}
