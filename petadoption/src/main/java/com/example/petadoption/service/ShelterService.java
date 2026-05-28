package com.example.petadoption.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.petadoption.dto.ShelterDto;
import com.example.petadoption.exception.BusinessException;
import com.example.petadoption.exception.ResourceNotFoundException;
import com.example.petadoption.model.Shelter;
import com.example.petadoption.repository.ShelterRepository;

@Service
public class ShelterService {

    private final ShelterRepository shelterRepository;

    public ShelterService(ShelterRepository shelterRepository) {
        this.shelterRepository = shelterRepository;
    }

    public List<ShelterDto> findAll() {
        return shelterRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public ShelterDto findById(Long id) {
        return toDto(findEntityById(id));
    }

    public ShelterDto save(ShelterDto shelterDto) {
        Shelter shelter = shelterDto.getId() == null
                ? new Shelter()
                : findEntityById(shelterDto.getId());

        shelter.setName(shelterDto.getName());
        shelter.setAddress(shelterDto.getAddress());
        shelter.setPhone(shelterDto.getPhone());
        shelter.setEmail(shelterDto.getEmail());

        return toDto(shelterRepository.save(shelter));
    }

    public void delete(Long id) {
        Shelter shelter = findEntityById(id);

        if (shelter.getPets() != null && !shelter.getPets().isEmpty()) {
        throw new BusinessException("No puedes eliminar un refugio porque tiene mascotas asociadas");
        }

        shelterRepository.delete(shelter);
}


    public Shelter findEntityById(Long id) {
        return shelterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontro el refugio con id " + id));
    }

    private ShelterDto toDto(Shelter shelter) {
        return new ShelterDto(
                shelter.getId_shelters(),
                shelter.getName(),
                shelter.getAddress(),
                shelter.getPhone(),
                shelter.getEmail());
    }
}
