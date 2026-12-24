package com.boulhosa.banco_contas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class BancoContasApplication {

	public static void main(String[] args) {
		SpringApplication.run(BancoContasApplication.class, args);
	}

}
