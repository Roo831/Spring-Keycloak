package com.example.keycloakdemo.service;


import com.example.keycloakdemo.dto.UserReadDto;
import com.example.keycloakdemo.entity.Role;
import com.example.keycloakdemo.entity.User;
import com.example.keycloakdemo.exception.EntityAlreadyExistsException;
import com.example.keycloakdemo.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;



@Service
@Transactional(readOnly = true)
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;


    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Transactional
    public User create(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new EntityAlreadyExistsException("Пользователь с таким email уже существует");
        }
        return userRepository.save(user);
    }


    @Override
    public User loadUserByUsername(String username) {
        return userRepository.findByEmail(username).orElseThrow(() -> new EntityNotFoundException("Пользователя " + username + " не существует"));
    }

    @Transactional
    public void changeUserRole(String username, String role) {
        Role validatedRole = Role.fromValue(role)
                .orElseThrow(() -> new IllegalArgumentException("Недопустимая роль: " + role));

       User user = loadUserByUsername(username);
       user.setRole(validatedRole);
    }

    @Transactional
    public UserReadDto getUserByUsername(String username) {
        User user = loadUserByUsername(username);
        return new UserReadDto(user.getEmail(), user.getCreatedAt(), user.getRole().toString());
    }
}