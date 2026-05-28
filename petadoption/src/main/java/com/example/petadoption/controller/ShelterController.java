package com.example.petadoption.controller;

import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.petadoption.dto.ShelterDto;
import com.example.petadoption.service.ShelterService;

@RestController
@RequestMapping("/api/shelters")
public class ShelterController {

    private final ShelterService shelterService;

    public ShelterController(ShelterService shelterService) {
        this.shelterService = shelterService;
    }

    @GetMapping
    public List<ShelterDto> getAllShelters() {
        return shelterService.findAll();
    }

    @GetMapping("/{id}")
    public ShelterDto getShelterById(@PathVariable Long id) {
        return shelterService.findById(id);
    }

    @PostMapping
    public ResponseEntity<ShelterDto> createShelter(@Valid @RequestBody ShelterDto shelterDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(shelterService.save(shelterDto));
    }

    @PutMapping("/{id}")
    public ShelterDto updateShelter(@PathVariable Long id, @Valid @RequestBody ShelterDto shelterDto) {
        shelterDto.setId(id);
        return shelterService.save(shelterDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShelter(@PathVariable Long id) {
        shelterService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
