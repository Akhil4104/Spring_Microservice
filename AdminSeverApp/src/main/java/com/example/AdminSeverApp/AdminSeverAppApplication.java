package com.example.AdminSeverApp;

import de.codecentric.boot.admin.server.config.EnableAdminServer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableAdminServer
public class AdminSeverAppApplication {
	public static void main(String[] args) {
		SpringApplication.run(AdminSeverAppApplication.class, args);
	}

}
