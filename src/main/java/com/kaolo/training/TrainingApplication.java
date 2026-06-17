package com.kaolo.training;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale de démarrage de l'application KAOLO IT Training Platform.
 * Cette annotation active la configuration automatique de Spring Boot.
 */
@SpringBootApplication
public class TrainingApplication {

    public static void main(String[] args) {
        SpringApplication.run(TrainingApplication.class, args);
        System.out.println("==============================================");
        System.out.println("  KAOLO IT Training Platform démarré !");
        System.out.println("  API disponible sur : http://localhost:8080");
        System.out.println("==============================================");
    }
}
