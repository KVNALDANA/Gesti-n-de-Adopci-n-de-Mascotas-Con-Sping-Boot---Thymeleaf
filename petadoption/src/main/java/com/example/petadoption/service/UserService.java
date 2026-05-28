package com.example.petadoption.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.petadoption.dto.UserDto;
import com.example.petadoption.exception.BusinessException;
import com.example.petadoption.exception.ResourceNotFoundException;
import com.example.petadoption.model.User;
import com.example.petadoption.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserDto> findAll() {
        return userRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public UserDto findById(Long id) {
        return toDto(findEntityById(id));
    }

    public UserDto save(UserDto userDto) {
        User user = userDto.getId() == null
                ? new User()
                : findEntityById(userDto.getId());

        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPhone(userDto.getPhone());
        user.setAddress(userDto.getAddress());

        return toDto(userRepository.save(user));
    }

    public void delete(Long id) {
        User user = findEntityById(id);

        if (user.getRequests() != null && !user.getRequests().isEmpty()) {
        throw new BusinessException("No puedes eliminar un usuario porque tiene solicitudes asociadas");
        }

        userRepository.delete(user);
}


    public User findEntityById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontro el usuario con id " + id));
    }

    private UserDto toDto(User user) {
        return new UserDto(
                user.getId_user(),
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getAddress());
    }
}
