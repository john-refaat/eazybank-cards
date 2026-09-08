package com.eazybytes.cards.service.impl;

import com.eazybytes.cards.dto.CardRequest;
import com.eazybytes.cards.dto.CardResponse;
import com.eazybytes.cards.entities.Card;
import com.eazybytes.cards.exceptions.AlreadyExistsException;
import com.eazybytes.cards.exceptions.ResourceNotFoundException;
import com.eazybytes.cards.mapper.CardMapper;
import com.eazybytes.cards.repository.CardRepository;
import com.eazybytes.cards.service.CardNumberGenerator;
import com.eazybytes.cards.service.CardService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Author: john
 * Date: 9/4/26
 */
@Service
@RequiredArgsConstructor
public class CardServiceImpl implements CardService {

    private final CardRepository cardRepository;
    private final CardNumberGenerator randomCardNumberGenerator;

    @Override
    @Transactional
    public CardResponse createCard(CardRequest cardRequest) {
        cardRepository.findByPhoneNumber(cardRequest.getPhoneNumber())
                .ifPresent(existingCard -> {
                    throw new AlreadyExistsException("Card already exists for the given phone number");
                });

        Card card = generateNewCard(cardRequest);
        cardRepository.save(card);
        return CardMapper.mapToCardResponse(card);
    }

    private @NonNull Card generateNewCard(CardRequest cardRequest) {
        Card card = CardMapper.mapToCard(cardRequest, new Card());
        card.setCardNumber(randomCardNumberGenerator.generate());
        card.setAmountUsed(BigDecimal.ZERO);
        card.setAvailableAmount(card.getTotalLimit());
        return card;
    }


    @Override
    @Transactional(readOnly = true)
    public CardResponse fetchCardByPhoneNumber(String phoneNumber) {
        Card card = cardRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Card not found for the given phone number"));
        return CardMapper.mapToCardResponse(card);
    }

    @Override
    @Transactional(readOnly = true)
    public CardResponse fetchCardByCardNumber(String cardNumber) {
        Card card = cardRepository.findByCardNumber(cardNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Card not found for the given card number"));
        return CardMapper.mapToCardResponse(card);
    }

    @Override
    @Transactional
    public boolean updateCard(String cardNumber, CardRequest cardRequest) {
        Card card = cardRepository.findByCardNumber(cardNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Card not found for the given card number"));

        // If the phone number in the request is different from the existing card's phone number
        // Check if a card already exists for the new phone number
        if (!Objects.equals(cardRequest.getPhoneNumber(), card.getPhoneNumber())) {
            cardRepository.findByPhoneNumber(cardRequest.getPhoneNumber())
                    .ifPresent(existingCard -> {
                        throw new AlreadyExistsException("A card already exists for the new phone number");
                    });
        }

        if (cardRequest.getAvailableAmount() == null)
            cardRequest.setAvailableAmount(cardRequest.getTotalLimit().subtract(cardRequest.getAmountUsed()));
        CardMapper.mapToCard(cardRequest, card);

        cardRepository.save(card);
        return true;
    }

    @Override
    @Transactional
    public boolean deleteCard(String cardNumber) {
        Card card = cardRepository.findByCardNumber(cardNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Card not found for the given card number"));
        cardRepository.delete(card);
        return true;
    }
}
