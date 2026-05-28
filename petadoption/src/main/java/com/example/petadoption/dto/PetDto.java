package com.example.petadoption.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PetDto {

    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String name;

    @NotBlank(message = "La especie es obligatoria")
    private String species;

    @NotNull(message = "La edad es obligatoria")
    @Min(value = 0, message = "La edad no puede ser negativa")
    private Integer age;

    @NotBlank(message = "El estado de salud es obligatorio")
    private String healthStatus;

    @NotBlank(message = "El estado de adopcion es obligatorio")
    private String adoptionStatus;

    @NotNull(message = "Debe seleccionar un refugio")
    private Long shelterId;

    private String shelterName;
}
