package com.eazybytes.cards.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Author: john
 * Date: 9/4/26
 */
@Schema(name = "Response", description = "Response DTO for card operations")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GenericResponse {

    private String statusCode;
    private String message;
}
