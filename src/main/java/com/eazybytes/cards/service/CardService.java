package com.eazybytes.cards.service;

import com.eazybytes.cards.dto.CardRequest;
import com.eazybytes.cards.dto.CardResponse;

public interface CardService {

    /**
     * Creates a new card for the given phone number
     *
     * @param card - Card details to create
     */
    CardResponse createCard(CardRequest card);

    /**
     * Fetches card details for the given phone number
     *
     * @param phoneNumber - Phone number of the customer
     * @return CardDto - Card details
     */
    CardResponse fetchCardByPhoneNumber(String phoneNumber);

    /**
     * Fetches card details for the given card number
     *
     * @param cardNumber - Card number of the customer
     * @return CardDto - Card details
     */
    CardResponse fetchCardByCardNumber(String cardNumber);

    /**
     * Updates card details
     *
     * @param cardNumber  - Card number of the card to update
     * @param cardRequest - Card details to update
     * @return boolean - true if update is successful, false otherwise
     */
    boolean updateCard(String cardNumber, CardRequest cardRequest);

    /**
     * Deletes card for the given phone number
     *
     * @param cardNumber - Card number to be deleted
     * @return boolean - true if deletion is successful, false otherwise
     */
    boolean deleteCard(String cardNumber);

}
