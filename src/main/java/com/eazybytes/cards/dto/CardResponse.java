package com.eazybytes.cards.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * Author: john
 * Date: 9/4/26
 */
@Schema(name = "Card Response", description = "Card details")
public record CardResponse(
        String cardNumber,
        String phoneNumber,
        String cardType,

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        BigDecimal totalLimit,

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        BigDecimal amountUsed,

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        BigDecimal availableAmount
) {}
