package com.sable.sable;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
// Scanne toutes les classes annotées avec @Entity dans le projet
@EntityScan("com.sable.sable")
// Scanne toutes les interfaces JpaRepository dans le projet
@EnableJpaRepositories("com.sable.sable")
public class SableApplication { // Test modification

	public static void main(String[] args) {
		SpringApplication.run(SableApplication.class, args);
		System.err.println("jenkins mise ne palce et maintenant cle token ee  ");
	}

}
