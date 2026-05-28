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

import com.example.petadoption.dto.ShelterDto;
import com.example.petadoption.service.ShelterService;

@Controller
@RequestMapping("/shelters")
public class ShelterViewController {

    private final ShelterService shelterService;

    public ShelterViewController(ShelterService shelterService) {
        this.shelterService = shelterService;
    }

    @GetMapping
    public String listShelters(Model model) {
        populateModel(model, new ShelterDto());
        return "shelters";
    }

    @GetMapping("/{id}/edit")
    public String editShelter(@PathVariable Long id, Model model) {
        populateModel(model, shelterService.findById(id));
        return "shelters";
    }

    @PostMapping("/save")
    public String saveShelter(
            @Valid @ModelAttribute("shelterForm") ShelterDto shelterDto,
            BindingResult result,
            Model model) {
        if (result.hasErrors()) {
            populateModel(model, shelterDto);
            return "shelters";
        }

        shelterService.save(shelterDto);
        return "redirect:/shelters";
    }

    @PostMapping("/{id}/delete")
    public String deleteShelter(@PathVariable Long id) {
        shelterService.delete(id);
        return "redirect:/shelters";
    }

    private void populateModel(Model model, ShelterDto shelterDto) {
        model.addAttribute("shelters", shelterService.findAll());
        model.addAttribute("shelterForm", shelterDto);
        model.addAttribute("editing", shelterDto.getId() != null);
    }
}
