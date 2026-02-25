package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UserApplication {
    public static void main(String[] args) {
        SpringApplication.run(UserApplication.class, args);
        System.out.println("--- Приложение запущено! ---");
        System.out.println("Swagger UI доступен по адресу: http://localhost:8080/swagger-ui/index.html");
    }
}