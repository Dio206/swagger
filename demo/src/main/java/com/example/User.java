package com.example;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Сущность пользователя")
public class User {
    @Schema(description = "Уникальный идентификатор", example = "1")
    private Long id;
    
    @Schema(description = "Имя пользователя", example = "Иван Иванов")
    private String name;
    
    @Schema(description = "Электронная почта", example = "ivan@example.com")
    private String email;

    // Конструкторы, геттеры и сеттеры
    public User(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}