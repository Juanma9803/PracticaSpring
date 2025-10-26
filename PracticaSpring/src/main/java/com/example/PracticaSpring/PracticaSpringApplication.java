package com.example.PracticaSpring;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PracticaSpringApplication {


	public static void main(String[] args) {
        cargarEnv();
        SpringApplication.run(PracticaSpringApplication.class, args);
	}
    public static void cargarEnv() {
        Dotenv dotenv = Dotenv.load();

        System.setProperty("BD_URL", dotenv.get("BD_URL"));
        System.setProperty("BD_USERNAME", dotenv.get("BD_USERNAME"));
        System.setProperty("BD_PASSWORD", dotenv.get("BD_PASSWORD"));
    }

}
