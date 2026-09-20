package com.eazybytes.cards;

import com.eazybytes.cards.dto.BuildInfo;
import com.eazybytes.cards.dto.ContactInfo;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties({ContactInfo.class, BuildInfo.class})
@OpenAPIDefinition(
		info = @Info(
				title = "Cards API",
				version = "1.0",
				description = "Documentation Cards API Microservice v1.0",
				contact = @Contact(
						name = "John Estefanos",
						email = "johnrstefanos@gmail.com"
				)
		)
)
public class CardsApplication {

	public static void main(String[] args) {
		SpringApplication.run(CardsApplication.class, args);
	}

}
