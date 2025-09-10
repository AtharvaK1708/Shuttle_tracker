package com.ood_project.evening_shuttle;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

// Name: Atharva Kulkarni
// SUID: 782904050
// Email: akulka15@syr.edu

// Entry point of the web application, run this file to start the server

@SpringBootApplication
public class EveningShuttleEntryPoint {

	public static void main(String[] args) {
		SpringApplication.run(EveningShuttleEntryPoint.class, args);
	}

	@Bean
	public RestTemplate restTemplate() {
		return new RestTemplate();
	}
}