package com.cognizant.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class CircuitBreakerController {
	
	@Autowired
	private CircuitBreakerFactory<?, ?> CircuitBreakerFactory;
	
	@GetMapping
	public String home() {
		 RestTemplate rt= new RestTemplate();

		return CircuitBreakerFactory.create("myservice")
				.run(()->rt.getForObject("http://localhost:8081", String.class)
						, Throwable -> fallbackResponse(Throwable));
		
	}
	
	public String fallbackResponse(Throwable ex) {
		return "Fallback Method";
	} 
	
}
