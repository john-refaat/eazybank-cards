package com.eazybytes.cards.dto;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Author: john
 * Date: 9/18/26
 */
@ConfigurationProperties(prefix = "build")
public record BuildInfo(
        String version) {
}
