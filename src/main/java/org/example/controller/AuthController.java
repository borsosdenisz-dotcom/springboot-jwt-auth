package org.example.controller;
import org.example.security.User;

import org.example.repository.UserRepository;
import org.example.security.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.Data;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            return "Felhasználónév már foglalt!";
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER");  // <--- ide csak USER vagy ADMIN!

        userRepository.save(user);
        return "Sikeres regisztráció!";
    }


    @PostMapping("/login")
    public Map<String, String> login(@RequestBody LoginRequest request) {
        var user = userRepository.findByUsername(request.getUsername());
        if (user.isEmpty() || !passwordEncoder.matches(request.getPassword(), user.get().getPassword())) {
            return Collections.singletonMap("error", "Hibás felhasználónév vagy jelszó!");
        }

        String token = jwtService.generateToken(user.get().getUsername());
        return Collections.singletonMap("token", token);
    }



    @Data
    public static class RegisterRequest {
        private String username;
        private String password;
    }

    @Data
    public static class LoginRequest {
        private String username;
        private String password;
    }
}