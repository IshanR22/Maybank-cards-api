package com.maybank.cards.card.dto;

import com.maybank.cards.card.Card;

import java.math.BigDecimal;
import java.time.Instant;


public record CardResponse(
        Long id,
        String cardNumber,
        String cardholderName,
        String cardType,
        BigDecimal creditLimit,
        String status,
        Instant createdAt,
        Instant updatedAt
) {
    public static CardResponse from(Card card) {
        return new CardResponse(
                card.getId(),
                mask(card.getCardNumber()),
                card.getCardholderName(),
                card.getCardType().name(),
                card.getCreditLimit(),
                card.getStatus().name(),
                card.getCreatedAt(),
                card.getUpdatedAt()
        );
    }

    private static String mask(String cardNumber) {
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }
}
