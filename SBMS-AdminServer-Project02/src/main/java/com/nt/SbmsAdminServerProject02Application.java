package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import de.codecentric.boot.admin.server.config.EnableAdminServer;

@SpringBootApplication
@EnableAdminServer
public class SbmsAdminServerProject02Application {

	public static void main(String[] args) {
		SpringApplication.run(SbmsAdminServerProject02Application.class, args);
	}

}
