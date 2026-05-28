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

import com.example.petadoption.dto.UserDto;
import com.example.petadoption.service.UserService;

@Controller
@RequestMapping("/users")
public class UserViewController {

    private final UserService userService;

    public UserViewController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String listUsers(Model model) {
        populateModel(model, new UserDto());
        return "users";
    }

    @GetMapping("/{id}/edit")
    public String editUser(@PathVariable Long id, Model model) {
        populateModel(model, userService.findById(id));
        return "users";
    }

    @PostMapping("/save")
    public String saveUser(@Valid @ModelAttribute("userForm") UserDto userDto, BindingResult result, Model model) {
        if (result.hasErrors()) {
            populateModel(model, userDto);
            return "users";
        }

        userService.save(userDto);
        return "redirect:/users";
    }

    @PostMapping("/{id}/delete")
    public String deleteUser(@PathVariable Long id) {
        userService.delete(id);
        return "redirect:/users";
    }

    private void populateModel(Model model, UserDto userDto) {
        model.addAttribute("users", userService.findAll());
        model.addAttribute("userForm", userDto);
        model.addAttribute("editing", userDto.getId() != null);
    }
}
