package com.eazybytes.cards.service.impl;

import com.eazybytes.cards.repository.CardRepository;
import com.eazybytes.cards.service.CardNumberGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;

/**
 * Author: john
 * Date: 9/4/26
 */
@Service
@RequiredArgsConstructor
public class RandomCardNumberGenerator implements CardNumberGenerator {

    private static final long MIN_CARD_NUMBER = 1_000_000_000_000_000L; // 16 digits, no leading zero
    private static final long MAX_CARD_NUMBER = 9_999_999_999_999_999L;
    private static final long RANGE = MAX_CARD_NUMBER - MIN_CARD_NUMBER + 1;
    private static final int MAX_ATTEMPTS = 10;

    // SecureRandom is thread-safe; a single shared instance is fine and preferred.
    private static final SecureRandom RANDOM = new SecureRandom();

    private final CardRepository cardRepository;

    @Override
    public String generate() {
        for (int attempt = 0; attempt < MAX_ATTEMPTS; attempt++) {
            String cardNumber = String.valueOf(MIN_CARD_NUMBER + RANDOM.nextLong(RANGE));
            if (!cardRepository.existsByCardNumber(cardNumber)) {
                return cardNumber;
            }
        }
        throw new IllegalStateException(
                "Unable to generate a unique card number after " + MAX_ATTEMPTS + " attempts");
    }
}
