package com.eazybytes.cards.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Constraint;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.Payload;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.math.BigDecimal;

/**
 * Author: john
 * Date: 9/4/26
 */
@Schema(name = "Card Request", description = "Card details")
@Data
@AllArgsConstructor
@NoArgsConstructor
@CardRequest.CardBalanceValid
public class CardRequest {

    @Schema(name = "phoneNumber", description = "Phone number of the customer", example = "4354437687")
    @NotBlank(message = "Phone number is mandatory")
    @Pattern(regexp = "\\d{10}", message = "Phone number must be 10 digits")
    private String phoneNumber;

    @Schema(name = "cardType", description = "Type of the card", example = "Credit Card")
    @NotBlank(message = "Card type is mandatory")
    private String cardType;

    @Schema(name = "totalLimit", description = "Total limit available against the card", example = "100000")
    @NotNull(message = "Total limit is mandatory")
    @Positive(message = "Total limit should be greater than zero")
    @Digits(integer = 11, fraction = 4, message = "Total limit should have maximum 11 digits with 4 decimal places")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal totalLimit;

    @Schema(name = "amountUsed", description = "Total amount already used from the card limit", example = "1000")
    //@NotNull(message = "Amount used is mandatory")
    @PositiveOrZero(message = "Amount used should be equal or greater than zero")
    @Digits(integer = 11, fraction = 4, message = "Amount used should have maximum 11 digits with 4 decimal places")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal amountUsed;

    @Schema(name = "availableAmount", description = "Amount still available against the card limit", example = "99000")
    //@NotNull(message = "Available amount is mandatory")
    @PositiveOrZero(message = "Available amount should be equal or greater than zero")
    @Digits(integer = 11, fraction = 4, message = "Available amount should have maximum 11 digits with 4 decimal places")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal availableAmount;

    @Target({ElementType.TYPE})
    @Retention(RetentionPolicy.RUNTIME)
    @Constraint(validatedBy = CardBalanceValidator.class)
    @Documented
    public @interface CardBalanceValid {
        String message() default "Amount used plus available amount must equal total limit";

        Class<?>[] groups() default {};

        Class<? extends Payload>[] payload() default {};
    }

    public static class CardBalanceValidator implements ConstraintValidator<CardBalanceValid, CardRequest> {
        @Override
        public boolean isValid(CardRequest cardRequest, ConstraintValidatorContext context) {
            if (cardRequest.getTotalLimit() == null || cardRequest.getAmountUsed() == null
                    || cardRequest.getAvailableAmount() == null) {
                return true;
            }
            BigDecimal sum = cardRequest.getAmountUsed().add(cardRequest.getAvailableAmount());
            return sum.compareTo(cardRequest.getTotalLimit()) == 0;
        }
    }

}
