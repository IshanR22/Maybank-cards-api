package com.maybank.cards.card.dto;

import com.maybank.cards.card.Card.CardStatus;
import com.maybank.cards.card.Card.CardType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;


public record CardRequest(

        @NotBlank
        @Pattern(regexp = "\\d{16}", message = "cardNumber must be 16 digits")
        String cardNumber,

        @NotBlank
        @Size(max = 100)
        String cardholderName,

        @NotNull
        CardType cardType,

        @NotNull
        @DecimalMin(value = "0.00")
        BigDecimal creditLimit,

        CardStatus status
) {
}
