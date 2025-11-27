package dev.julio.security.controller;

import dev.julio.security.dtos.UserRegisterDto;
import dev.julio.security.dtos.UserResponseDto;
import dev.julio.security.model.User;
import dev.julio.security.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/register")
    public ResponseEntity registerUser(@RequestBody @Valid UserRegisterDto user) {
        this.userRepository.findByUsername(user.username()).ifPresent(existingUser -> {
            throw new RuntimeException();
        });

        String encryptPassword = new BCryptPasswordEncoder().encode(user.password());

        User newUser = User.createFromDto(user, encryptPassword);
        this.userRepository.save(newUser);

        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity getAllUser() {
        List<UserResponseDto> userList = this.userRepository.findAll().stream()
                .map(UserResponseDto::fromEntity).toList();

        return ResponseEntity.ok(userList);
    }
}
