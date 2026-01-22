package com.example.javaEureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class JavaEurekaApplication {

	public static void main(String[] args) {
		SpringApplication.run(JavaEurekaApplication.class, args);
	}

}
