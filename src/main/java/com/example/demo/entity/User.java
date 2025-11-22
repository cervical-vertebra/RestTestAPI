package com.example.demo.entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;// @Data не завелся(

@Getter
@Setter
@Entity // Отмечаем класс как JPA-сущность
@Table(name = "тест_таблицы") // Указываем название таблицы
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Автоматическая генерация ID
    private Long id;

    @Column(nullable = false) // Поле не может быть пустым
    private String name;

    @Column(nullable = false, unique = true) // Уникальный email
    private String email;

    @Column(nullable = false)
    private Integer age;

    public User(Long id, String name, String email, int age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
    }
}
