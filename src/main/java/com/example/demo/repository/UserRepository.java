package com.example.demo.repository;

import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository предоставляет готовые методы для работы с БД
public interface UserRepository extends JpaRepository<User, Long>{
}
