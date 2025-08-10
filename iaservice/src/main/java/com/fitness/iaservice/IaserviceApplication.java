package com.fitness.iaservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@SpringBootApplication
@EnableMongoAuditing
public class IaserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(IaserviceApplication.class, args);
	}

}
