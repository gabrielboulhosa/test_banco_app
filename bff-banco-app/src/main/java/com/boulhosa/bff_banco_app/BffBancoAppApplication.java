package com.boulhosa.bff_banco_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class BffBancoAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(BffBancoAppApplication.class, args);
	}

}
