package com.example.petadoption.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_pet;

    private String name;
    private String species;
    private Integer age;
    private String health_status;
    private String adoption_status;

    @ManyToOne
    @JoinColumn(name = "shelters_id")
    @JsonBackReference(value = "shelter-pets")
    private Shelter shelter;

    @OneToMany(mappedBy = "pet")
    @JsonManagedReference(value = "pet-requests")
    private List<AdoptionRequest> requests;
}