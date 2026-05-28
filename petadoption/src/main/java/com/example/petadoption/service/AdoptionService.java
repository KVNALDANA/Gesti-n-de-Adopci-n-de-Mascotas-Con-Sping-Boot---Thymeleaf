package com.example.petadoption.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.petadoption.dto.AdoptionDto;
import com.example.petadoption.exception.BusinessException;
import com.example.petadoption.exception.ResourceNotFoundException;
import com.example.petadoption.model.Adoption;
import com.example.petadoption.model.Pet;
import com.example.petadoption.model.User;
import com.example.petadoption.repository.AdoptionRepository;
import com.example.petadoption.repository.PetRepository;

@Service
public class AdoptionService {

    private final AdoptionRepository adoptionRepository;
    private final UserService userService;
    private final PetRepository petRepository;

    public AdoptionService(
            AdoptionRepository adoptionRepository,
            UserService userService,
            PetRepository petRepository) {
        this.adoptionRepository = adoptionRepository;
        this.userService = userService;
        this.petRepository = petRepository;
    }

    public List<AdoptionDto> findAll() {
        return adoptionRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public AdoptionDto findById(Long id) {
        return toDto(findEntityById(id));
    }

    public AdoptionDto save(AdoptionDto adoptionDto) {
        User user = userService.findEntityById(adoptionDto.getUserId());
        Pet pet = findPetById(adoptionDto.getPetId());

        if (adoptionDto.getId() == null && "Adopted".equalsIgnoreCase(pet.getAdoption_status())) {
            throw new BusinessException("No se puede registrar una adopcion para una mascota ya adoptada");
        }

        Adoption adoption = adoptionDto.getId() == null
                ? new Adoption()
                : findEntityById(adoptionDto.getId());

        adoption.setAdoption_date(adoptionDto.getAdoptionDate());
        adoption.setUser(user);
        adoption.setPet(pet);

        pet.setAdoption_status("Adopted");
        petRepository.save(pet);

        return toDto(adoptionRepository.save(adoption));
    }

    public void delete(Long id) {
        Adoption adoption = findEntityById(id);
        adoptionRepository.delete(adoption);
    }

    public Adoption findEntityById(Long id) {
        return adoptionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontro la adopcion con id " + id));
    }

    private Pet findPetById(Long id) {
        return petRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontro la mascota con id " + id));
    }

    private AdoptionDto toDto(Adoption adoption) {
        return new AdoptionDto(
                adoption.getId_adoption(),
                adoption.getAdoption_date(),
                adoption.getUser() != null ? adoption.getUser().getId_user() : null,
                adoption.getUser() != null ? adoption.getUser().getName() : null,
                adoption.getPet() != null ? adoption.getPet().getId_pet() : null,
                adoption.getPet() != null ? adoption.getPet().getName() : null);
    }
}
