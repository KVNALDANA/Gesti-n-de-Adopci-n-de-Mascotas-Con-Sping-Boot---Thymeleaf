package com.example.petadoption.controller;

import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.petadoption.dto.AdoptionDto;
import com.example.petadoption.service.AdoptionService;

@RestController
@RequestMapping("/api/adoptions")
public class AdoptionController {

    private final AdoptionService adoptionService;

    public AdoptionController(AdoptionService adoptionService) {
        this.adoptionService = adoptionService;
    }

    @GetMapping
    public List<AdoptionDto> getAllAdoptions() {
        return adoptionService.findAll();
    }

    @GetMapping("/{id}")
    public AdoptionDto getAdoptionById(@PathVariable Long id) {
        return adoptionService.findById(id);
    }

    @PostMapping
    public ResponseEntity<AdoptionDto> createAdoption(@Valid @RequestBody AdoptionDto adoptionDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(adoptionService.save(adoptionDto));
    }

    @PutMapping("/{id}")
    public AdoptionDto updateAdoption(@PathVariable Long id, @Valid @RequestBody AdoptionDto adoptionDto) {
        adoptionDto.setId(id);
        return adoptionService.save(adoptionDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdoption(@PathVariable Long id) {
        adoptionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
