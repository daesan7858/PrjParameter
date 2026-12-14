package com.green.basic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ImportResource;

@SpringBootApplication
@ImportResource("classpath:beans.xml")
public class PrjBasicApplication {

	public static void main(String[] args) {
		SpringApplication.run(PrjBasicApplication.class, args);
	
	}

}
