package com.example.petadoption.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Shelter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_shelters;

    private String name;
    private String address;
    private String phone;
    private String email;

    @OneToMany(mappedBy = "shelter")
    @JsonManagedReference(value = "shelter-pets")
    private List<Pet> pets;
}