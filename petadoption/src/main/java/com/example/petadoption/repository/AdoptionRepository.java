package com.example.petadoption.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.petadoption.model.Adoption;

public interface AdoptionRepository extends JpaRepository<Adoption, Long> {

}