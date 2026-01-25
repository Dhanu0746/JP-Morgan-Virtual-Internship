package com.example.financialdashboard;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class FinancialdashboardApplication {

	public static void main(String[] args) {
		SpringApplication.run(FinancialdashboardApplication.class, args);
	}

}
	