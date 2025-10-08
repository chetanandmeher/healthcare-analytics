package com.healthcare.analytics;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

/**
 * Entry point of the application.
 * @author Chetanand Meher
 */
@EnableMethodSecurity(prePostEnabled = true)
@SpringBootApplication
public class HealthcareAnalyticsApplication {


	public static void main(String[] args) {
		SpringApplication.run(HealthcareAnalyticsApplication.class, args);
	}

}
