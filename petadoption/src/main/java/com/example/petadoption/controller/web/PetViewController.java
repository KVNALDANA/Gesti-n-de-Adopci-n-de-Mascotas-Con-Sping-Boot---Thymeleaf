package com.example.petadoption.controller.web;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.petadoption.dto.PetDto;
import com.example.petadoption.service.PetService;
import com.example.petadoption.service.ShelterService;

@Controller
@RequestMapping("/pets")
public class PetViewController {

    private final PetService petService;
    private final ShelterService shelterService;

    public PetViewController(PetService petService, ShelterService shelterService) {
        this.petService = petService;
        this.shelterService = shelterService;
    }

    @GetMapping
    public String listPets(Model model) {
        populateModel(model, new PetDto());
        return "pets";
    }

    @GetMapping("/{id}/edit")
    public String editPet(@PathVariable Long id, Model model) {
        populateModel(model, petService.findById(id));
        return "pets";
    }

    @PostMapping("/save")
    public String savePet(@Valid @ModelAttribute("petForm") PetDto petDto, BindingResult result, Model model) {
        if (result.hasErrors()) {
            populateModel(model, petDto);
            return "pets";
        }

        petService.save(petDto);
        return "redirect:/pets";
    }

    @PostMapping("/{id}/delete")
    public String deletePet(@PathVariable Long id) {
        petService.delete(id);
        return "redirect:/pets";
    }

    private void populateModel(Model model, PetDto petDto) {
        model.addAttribute("pets", petService.findAll());
        model.addAttribute("shelters", shelterService.findAll());
        model.addAttribute("petForm", petDto);
        model.addAttribute("editing", petDto.getId() != null);
    }
}
