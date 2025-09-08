package com.cairone.ms.cfgserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@EnableConfigServer
@SpringBootApplication
public class AppCfgServer {

	public static void main(String[] args) {
		SpringApplication.run(AppCfgServer.class, args);
	}

}
