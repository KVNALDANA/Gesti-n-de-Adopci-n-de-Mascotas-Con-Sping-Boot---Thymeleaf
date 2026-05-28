package com.example.petadoption.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.petadoption.dto.AdoptionRequestDto;
import com.example.petadoption.exception.BusinessException;
import com.example.petadoption.exception.ResourceNotFoundException;
import com.example.petadoption.model.AdoptionRequest;
import com.example.petadoption.model.Pet;
import com.example.petadoption.model.User;
import com.example.petadoption.repository.AdoptionRequestRepository;
import com.example.petadoption.repository.PetRepository;

@Service
public class AdoptionRequestService {

    private final AdoptionRequestRepository adoptionRequestRepository;
    private final UserService userService;
    private final PetRepository petRepository;

    public AdoptionRequestService(
            AdoptionRequestRepository adoptionRequestRepository,
            UserService userService,
            PetRepository petRepository) {
        this.adoptionRequestRepository = adoptionRequestRepository;
        this.userService = userService;
        this.petRepository = petRepository;
    }

    public List<AdoptionRequestDto> findAll() {
        return adoptionRequestRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public AdoptionRequestDto findById(Long id) {
        return toDto(findEntityById(id));
    }

    public AdoptionRequestDto save(AdoptionRequestDto requestDto) {
        User user = userService.findEntityById(requestDto.getUserId());
        Pet pet = findPetById(requestDto.getPetId());

        if ("Adopted".equalsIgnoreCase(pet.getAdoption_status())) {
            throw new BusinessException("No se puede solicitar una mascota que ya fue adoptada");
        }

        AdoptionRequest request = requestDto.getId() == null
                ? new AdoptionRequest()
                : findEntityById(requestDto.getId());

        request.setRequest_date(requestDto.getRequestDate());
        request.setStatus(requestDto.getStatus());
        request.setUser(user);
        request.setPet(pet);

        return toDto(adoptionRequestRepository.save(request));
    }

    public AdoptionRequestDto approve(Long id) {
        AdoptionRequest request = findEntityById(id);
        Pet pet = request.getPet();

        if ("Adopted".equalsIgnoreCase(pet.getAdoption_status())) {
            throw new BusinessException("Esta mascota ya fue adoptada");
        }

        request.setStatus("Approved");
        pet.setAdoption_status("Adopted");

        petRepository.save(pet);
        return toDto(adoptionRequestRepository.save(request));
    }

    public void delete(Long id) {
        AdoptionRequest request = findEntityById(id);
        adoptionRequestRepository.delete(request);
    }

    public AdoptionRequest findEntityById(Long id) {
        return adoptionRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontro la solicitud con id " + id));
    }

    private Pet findPetById(Long id) {
        return petRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontro la mascota con id " + id));
    }

    private AdoptionRequestDto toDto(AdoptionRequest request) {
        return new AdoptionRequestDto(
                request.getId_request(),
                request.getRequest_date(),
                request.getStatus(),
                request.getUser() != null ? request.getUser().getId_user() : null,
                request.getUser() != null ? request.getUser().getName() : null,
                request.getPet() != null ? request.getPet().getId_pet() : null,
                request.getPet() != null ? request.getPet().getName() : null);
    }
}
