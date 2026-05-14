package com.odyssey.odyssey_academy_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class OdysseyAcademyBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(OdysseyAcademyBackendApplication.class, args);

			BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
			System.out.println(encoder.encode("admin123"));
			System.out.println(encoder.encode("student123"));

		System.out.println("---done------------");
	}

}
