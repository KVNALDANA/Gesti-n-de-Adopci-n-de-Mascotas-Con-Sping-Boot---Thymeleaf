package com.example.petadoption.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.petadoption.dto.PetDto;
import com.example.petadoption.exception.BusinessException;
import com.example.petadoption.exception.ResourceNotFoundException;
import com.example.petadoption.model.Pet;
import com.example.petadoption.model.Shelter;
import com.example.petadoption.repository.PetRepository;

@Service
public class PetService {

    private final PetRepository petRepository;
    private final ShelterService shelterService;

    public PetService(PetRepository petRepository, ShelterService shelterService) {
        this.petRepository = petRepository;
        this.shelterService = shelterService;
    }

    public List<PetDto> findAll() {
        return petRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public PetDto findById(Long id) {
        return toDto(findEntityById(id));
    }

    public PetDto save(PetDto petDto) {
        Shelter shelter = shelterService.findEntityById(petDto.getShelterId());
        Pet pet = petDto.getId() == null
                ? new Pet()
                : findEntityById(petDto.getId());

        pet.setName(petDto.getName());
        pet.setSpecies(petDto.getSpecies());
        pet.setAge(petDto.getAge());
        pet.setHealth_status(petDto.getHealthStatus());
        pet.setAdoption_status(petDto.getAdoptionStatus());
        pet.setShelter(shelter);

        return toDto(petRepository.save(pet));
    }

    public void delete(Long id) {
        Pet pet = findEntityById(id);
        if (pet.getRequests() != null && !pet.getRequests().isEmpty()) {
            throw new BusinessException("No puedes eliminar una mascota que tiene solicitudes asociadas");
        }
        petRepository.delete(pet);
    }

    public Pet findEntityById(Long id) {
        return petRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontro la mascota con id " + id));
    }

    private PetDto toDto(Pet pet) {
        return new PetDto(
                pet.getId_pet(),
                pet.getName(),
                pet.getSpecies(),
                pet.getAge(),
                pet.getHealth_status(),
                pet.getAdoption_status(),
                pet.getShelter() != null ? pet.getShelter().getId_shelters() : null,
                pet.getShelter() != null ? pet.getShelter().getName() : null);
    }
}
