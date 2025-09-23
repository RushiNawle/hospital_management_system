package com.rushi.springboot_hospital_management_system.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

@Configuration
public class HospitalConfig {

	@Bean
	public OpenAPI hospitalApi() {
		
		return new OpenAPI().info(
				new Info()
				.title("Hospital Management System")
				.description("API documentation for managing Hospital,Ward,Doctor and Patient")
				.version("1.0.0")
				.contact(
						new Contact()
						.name("Rushikesh Nawle")
						.email("hospitalmanagementsystem@gmail.com")
						.url("www.hospitalmanagementsystem.com")
						)
				.license(
						new License()
						 .name("ISO2100")
		                 .url("https://www.isoCertification.co.in/2100/fake")
						
						)
				);
		
	}
}
