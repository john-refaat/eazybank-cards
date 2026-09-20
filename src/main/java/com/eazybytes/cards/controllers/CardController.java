package com.eazybytes.cards.controllers;

import com.eazybytes.cards.dto.*;
import com.eazybytes.cards.service.CardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

/**
 * Author: john
 * Date: 9/4/26
 */
@RestController
@RequestMapping(path = "/api/v1/cards", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
@Validated
@Tag(name = "CRUD REST APIs for Cards", description = "CRUD REST APIs to CREATE, READ, UPDATE and DELETE card details")
public class CardController {

    private final CardService cardService;

    private final BuildInfo buildInfo;

    private final ContactInfo contactInfo;


    @Operation(
            summary = "Create Card REST API",
            description = "REST API to create new Card inside EazyBank"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "HTTP Status CREATED",
                    headers = @Header(name = "Location", description = "URI of the created resource"),
                    content = @Content(
                            schema = @Schema(implementation = CardResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = GenericResponse.class)
                    )
            )
    })
    @PostMapping
    public ResponseEntity<CardResponse> createCard(
            @Valid @RequestBody CardRequest cardRequest) {
        CardResponse newCard = cardService.createCard(cardRequest);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{cardNumber}")
                .buildAndExpand(newCard.cardNumber())
                .toUri();
        return ResponseEntity.created(location).body(newCard);

    }

    @Operation(
            summary = "Fetch Card Details REST API",
            description = "REST API to fetch card details based on a phone number"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK",
                    useReturnTypeSchema = true
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = CardResponse.class)
                    )
            )
    })
    @GetMapping
    public CardResponse fetchCardDetails(
            @Valid @RequestParam
            @Pattern(regexp = "(^$|[0-9]{10})", message = "Phone number must be 10 digits")
            String phoneNumber) {
        return cardService.fetchCardByPhoneNumber(phoneNumber);
    }


    @Operation(
            summary = "Fetch Card Details by Card Number REST API",
            description = "REST API to fetch card details based on a card number"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK",
                    useReturnTypeSchema = true
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "HTTP Status Not Found",
                    content = @Content(
                            schema = @Schema(implementation = ProblemDetail.class)
                    )
            )
    })
    @GetMapping("/{cardNumber}")
    public CardResponse fetchCardDetailsByCardNumber(
            @Valid @PathVariable
            @Pattern(regexp = "(^$|[0-9]{16})", message = "Card number must be 16 digits")
            String cardNumber) {
        return cardService.fetchCardByCardNumber(cardNumber);
    }


    @Operation(
            summary = "Update Card Details REST API",
            description = "REST API to update card details based on a card number"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "417",
                    description = "Expectation Failed"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ProblemDetail.class)
                    )
            )
    })
    @PutMapping("/{cardNumber}")
    public GenericResponse updateCardDetails(@Pattern(regexp = "\\d{16}", message = "Card number must be 16 digits")
                                                 @PathVariable String cardNumber,
                                             @Valid @RequestBody CardRequest cardRequest) {
        cardService.updateCard(cardNumber, cardRequest);
        return new GenericResponse("200", "Card updated successfully");

    }

    @Operation(
            summary = "Delete Card Details REST API",
            description = "REST API to delete Card details based on a phone number"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "417",
                    description = "Expectation Failed"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ProblemDetail.class)
                    )
            )
    })
    @DeleteMapping
    public GenericResponse deleteCardDetails(
            @Valid @RequestParam
            @Pattern(regexp = "(^$|[0-9]{10})", message = "Phone number must be 10 digits")
            String phoneNumber) {
        cardService.deleteCard(phoneNumber);
        return new GenericResponse("200", "Card deleted successfully");
    }


    @GetMapping("/contact-info")
    public ContactInfo getContactInfo() {
        return contactInfo;
    }

    @GetMapping("/build-info")
    public BuildInfo getBuildInfo() {
        return buildInfo;
    }


}
