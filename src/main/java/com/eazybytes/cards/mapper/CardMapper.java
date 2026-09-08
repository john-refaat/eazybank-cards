package com.eazybytes.cards.mapper;

import com.eazybytes.cards.dto.CardRequest;
import com.eazybytes.cards.dto.CardResponse;
import com.eazybytes.cards.entities.Card;

/**
 * Author: john
 * Date: 9/4/26
 */
public final class CardMapper {

    private CardMapper() {
    }

    /**
     * Copies the mutable card details onto the given entity. The card number is
     * deliberately left untouched - it is issued once at creation time.
     */
    public static Card mapToCard(CardRequest cardRequest, Card card) {
        card.setPhoneNumber(cardRequest.getPhoneNumber()!=null ? cardRequest.getPhoneNumber() : card.getPhoneNumber());
        card.setCardType(cardRequest.getCardType()!=null ? cardRequest.getCardType() : card.getCardType());
        card.setTotalLimit(cardRequest.getTotalLimit()!=null ? cardRequest.getTotalLimit() : card.getTotalLimit());
        card.setAmountUsed(cardRequest.getAmountUsed()!=null ? cardRequest.getAmountUsed() : card.getAmountUsed());
        card.setAvailableAmount(cardRequest.getAvailableAmount()!=null ? cardRequest.getAvailableAmount() : card.getAvailableAmount());
        return card;
    }

    public static CardResponse mapToCardResponse(Card card) {
        return new CardResponse(card.getCardNumber(),
                card.getPhoneNumber(),
                card.getCardType(),
                card.getTotalLimit(),
                card.getAmountUsed(),
                card.getAvailableAmount());
    }
}
