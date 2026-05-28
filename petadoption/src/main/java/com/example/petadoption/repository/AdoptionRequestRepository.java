package com.example.petadoption.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.petadoption.model.AdoptionRequest;

public interface AdoptionRequestRepository extends JpaRepository<AdoptionRequest, Long> {

}