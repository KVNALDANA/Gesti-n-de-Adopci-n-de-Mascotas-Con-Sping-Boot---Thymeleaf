package com.example.petadoption.controller.web;

import java.time.LocalDate;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.petadoption.dto.AdoptionDto;
import com.example.petadoption.service.AdoptionService;
import com.example.petadoption.service.PetService;
import com.example.petadoption.service.UserService;

@Controller
@RequestMapping("/adoptions")
public class AdoptionViewController {

    private final AdoptionService adoptionService;
    private final UserService userService;
    private final PetService petService;

    public AdoptionViewController(
            AdoptionService adoptionService,
            UserService userService,
            PetService petService) {
        this.adoptionService = adoptionService;
        this.userService = userService;
        this.petService = petService;
    }

    @GetMapping
    public String listAdoptions(Model model) {
        AdoptionDto adoptionDto = new AdoptionDto();
        adoptionDto.setAdoptionDate(LocalDate.now());
        populateModel(model, adoptionDto);
        return "adoptions";
    }

    @GetMapping("/{id}/edit")
    public String editAdoption(@PathVariable Long id, Model model) {
        populateModel(model, adoptionService.findById(id));
        return "adoptions";
    }

    @PostMapping("/save")
    public String saveAdoption(
            @Valid @ModelAttribute("adoptionForm") AdoptionDto adoptionDto,
            BindingResult result,
            Model model) {
        if (result.hasErrors()) {
            populateModel(model, adoptionDto);
            return "adoptions";
        }

        adoptionService.save(adoptionDto);
        return "redirect:/adoptions";
    }

    @PostMapping("/{id}/delete")
    public String deleteAdoption(@PathVariable Long id) {
        adoptionService.delete(id);
        return "redirect:/adoptions";
    }

    private void populateModel(Model model, AdoptionDto adoptionDto) {
        model.addAttribute("adoptions", adoptionService.findAll());
        model.addAttribute("users", userService.findAll());
        model.addAttribute("pets", petService.findAll());
        model.addAttribute("adoptionForm", adoptionDto);
        model.addAttribute("editing", adoptionDto.getId() != null);
    }
}
