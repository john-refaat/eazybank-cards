package com.eazybytes.cards.repository;

import com.eazybytes.cards.entities.Card;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Author: john
 * Date: 9/4/26
 */
public interface CardRepository extends JpaRepository<Card, Long> {

    Optional<Card> findByPhoneNumber(String phoneNumber);

    Optional<Card> findByCardNumber(String cardNumber);

    boolean existsByCardNumber(String cardNumber);
}
