package com.cairone.ms.items;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class AppMsvcItems {

	public static void main(String[] args) {
		SpringApplication.run(AppMsvcItems.class, args);
	}

}
