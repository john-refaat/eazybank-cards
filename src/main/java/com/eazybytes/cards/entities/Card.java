package com.eazybytes.cards.entities;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

/**
 * Author: john
 * Date: 9/4/26
 */
@Entity
@Table(name = "cards")
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Card", description = "Card details held by EazyBank")
public class Card extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "card_id")
    @Schema(description = "Internal identifier of the card", example = "1")
    private Long cardId;

    @Column(name = "phone_number")
    @Schema(description = "Mobile number of the card holder", example = "4354437687")
    private String phoneNumber;

    @Column(name = "card_number", unique = true)
    @Schema(description = "Number of the card", example = "100646930341")
    private String cardNumber;

    @Column(name = "card_type")
    @Schema(description = "Type of the card", example = "Credit Card")
    private String cardType;

    @Column(name = "total_limit", precision = 15, scale = 4)
    @Schema(description = "Total limit available against the card", example = "100000")
    private BigDecimal totalLimit;

    @Column(name = "amount_used", precision = 15, scale = 4)
    @Schema(description = "Total amount already used from the card limit", example = "1000")
    private BigDecimal amountUsed;

    @Column(name = "available_amount", precision = 15, scale = 4)
    @Schema(description = "Amount still available against the card limit", example = "99000")
    private BigDecimal availableAmount;


}
