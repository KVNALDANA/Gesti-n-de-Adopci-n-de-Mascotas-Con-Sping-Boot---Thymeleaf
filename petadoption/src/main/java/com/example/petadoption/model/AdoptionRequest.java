package com.example.petadoption.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdoptionRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_request;

    private LocalDate request_date;

    private String status;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonBackReference(value = "user-requests")
    private User user;

    @ManyToOne
    @JoinColumn(name = "pet_id")
    @JsonBackReference(value = "pet-requests")
    private Pet pet;
}