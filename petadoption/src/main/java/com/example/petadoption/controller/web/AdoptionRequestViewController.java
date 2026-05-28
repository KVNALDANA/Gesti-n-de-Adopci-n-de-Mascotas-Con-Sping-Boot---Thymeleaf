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

import com.example.petadoption.dto.AdoptionRequestDto;
import com.example.petadoption.service.AdoptionRequestService;
import com.example.petadoption.service.PetService;
import com.example.petadoption.service.UserService;

@Controller
@RequestMapping("/requests")
public class AdoptionRequestViewController {

    private final AdoptionRequestService adoptionRequestService;
    private final UserService userService;
    private final PetService petService;

    public AdoptionRequestViewController(
            AdoptionRequestService adoptionRequestService,
            UserService userService,
            PetService petService) {
        this.adoptionRequestService = adoptionRequestService;
        this.userService = userService;
        this.petService = petService;
    }

    @GetMapping
    public String listRequests(Model model) {
        AdoptionRequestDto requestDto = new AdoptionRequestDto();
        requestDto.setRequestDate(LocalDate.now());
        populateModel(model, requestDto);
        return "requests";
    }

    @GetMapping("/{id}/edit")
    public String editRequest(@PathVariable Long id, Model model) {
        populateModel(model, adoptionRequestService.findById(id));
        return "requests";
    }

    @PostMapping("/save")
    public String saveRequest(
            @Valid @ModelAttribute("requestForm") AdoptionRequestDto requestDto,
            BindingResult result,
            Model model) {
        if (result.hasErrors()) {
            populateModel(model, requestDto);
            return "requests";
        }

        adoptionRequestService.save(requestDto);
        return "redirect:/requests";
    }

    @PostMapping("/{id}/approve")
    public String approveRequest(@PathVariable Long id) {
        adoptionRequestService.approve(id);
        return "redirect:/requests";
    }

    @PostMapping("/{id}/delete")
    public String deleteRequest(@PathVariable Long id) {
        adoptionRequestService.delete(id);
        return "redirect:/requests";
    }

    private void populateModel(Model model, AdoptionRequestDto requestDto) {
        model.addAttribute("requests", adoptionRequestService.findAll());
        model.addAttribute("users", userService.findAll());
        model.addAttribute("pets", petService.findAll());
        model.addAttribute("requestForm", requestDto);
        model.addAttribute("editing", requestDto.getId() != null);
    }
}
