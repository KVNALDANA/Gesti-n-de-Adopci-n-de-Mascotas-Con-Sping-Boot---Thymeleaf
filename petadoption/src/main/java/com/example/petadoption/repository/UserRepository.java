package com.example.petadoption.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.petadoption.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

}