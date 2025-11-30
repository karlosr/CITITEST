package com.citi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Clase principal del proyecto CitiTest
 * Aplicación Spring Boot con base de datos H2 y cache habilitado
 */
@SpringBootApplication(scanBasePackages = {"com.citi", "com.codility"})
@EntityScan("com.codility.entity")
@EnableJpaRepositories("com.codility.repository")
@EnableCaching
public class Main {
    
    /**
     * Método principal que ejecuta la aplicación Spring Boot
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("¡Iniciando CitiTest con base de datos H2!");
        SpringApplication.run(Main.class, args);
    }
}