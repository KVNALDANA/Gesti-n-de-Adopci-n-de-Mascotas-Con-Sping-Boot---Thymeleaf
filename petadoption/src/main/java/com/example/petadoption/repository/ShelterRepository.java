package com.example.petadoption.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.petadoption.model.Shelter;

public interface ShelterRepository extends JpaRepository<Shelter, Long> {

}