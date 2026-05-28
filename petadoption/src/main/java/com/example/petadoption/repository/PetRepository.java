package com.example.petadoption.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.petadoption.model.Pet;

public interface PetRepository extends JpaRepository<Pet, Long> {

}