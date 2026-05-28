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

import com.example.petadoption.dto.AdoptionRequestDto;
import com.example.petadoption.service.AdoptionRequestService;

@RestController
@RequestMapping("/api/requests")
public class AdoptionRequestController {

    private final AdoptionRequestService adoptionRequestService;

    public AdoptionRequestController(AdoptionRequestService adoptionRequestService) {
        this.adoptionRequestService = adoptionRequestService;
    }

    @GetMapping
    public List<AdoptionRequestDto> getAllRequests() {
        return adoptionRequestService.findAll();
    }

    @GetMapping("/{id}")
    public AdoptionRequestDto getRequestById(@PathVariable Long id) {
        return adoptionRequestService.findById(id);
    }

    @PostMapping
    public ResponseEntity<AdoptionRequestDto> createRequest(@Valid @RequestBody AdoptionRequestDto requestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(adoptionRequestService.save(requestDto));
    }

    @PutMapping("/{id}")
    public AdoptionRequestDto updateRequest(
            @PathVariable Long id,
            @Valid @RequestBody AdoptionRequestDto requestDto) {
        requestDto.setId(id);
        return adoptionRequestService.save(requestDto);
    }

    @PutMapping("/{id}/approve")
    public AdoptionRequestDto approveRequest(@PathVariable Long id) {
        return adoptionRequestService.approve(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRequest(@PathVariable Long id) {
        adoptionRequestService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
