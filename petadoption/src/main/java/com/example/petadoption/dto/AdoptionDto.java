package com.example.petadoption.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdoptionDto {

    private Long id;

    @NotNull(message = "La fecha de adopcion es obligatoria")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate adoptionDate;

    @NotNull(message = "Debe seleccionar un usuario")
    private Long userId;

    private String userName;

    @NotNull(message = "Debe seleccionar una mascota")
    private Long petId;

    private String petName;
}
