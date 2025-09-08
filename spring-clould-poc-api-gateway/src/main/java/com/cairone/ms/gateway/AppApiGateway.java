package com.cairone.ms.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import reactor.core.publisher.Hooks;

@SpringBootApplication
public class AppApiGateway {

	public static void main(String[] args) {

		// For reactive applications using Reactor, automatic context propagation is crucial for carrying
		// tracing information (like trace ID and span ID) across reactive chains
		Hooks.enableAutomaticContextPropagation();

		SpringApplication.run(AppApiGateway.class, args);
	}

}
