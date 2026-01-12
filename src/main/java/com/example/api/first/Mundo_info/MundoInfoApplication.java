package com.example.api.first.Mundo_info;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MundoInfoApplication {

	public static void main(String[] args) {
		SpringApplication.run(MundoInfoApplication.class, args);
	}

}
