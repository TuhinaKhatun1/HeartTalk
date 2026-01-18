package com.hearttalk.hearttalk_backend.controller;

import com.hearttalk.hearttalk_backend.dto.LoginRequest;
import com.hearttalk.hearttalk_backend.model.User;
import com.hearttalk.hearttalk_backend.repository.UserRepository;
import com.hearttalk.hearttalk_backend.security.JwtUtil;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;  

    public AuthController(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtUtil jwtUtil
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    // ================= SIGNUP =================
   @PostMapping("/signup")
public ResponseEntity<?> signup(@RequestBody User user) {

    if (userRepository.findByEmail(user.getEmail()).isPresent()) {
        return ResponseEntity
                .badRequest()
                .body(Map.of("error", "Email already registered"));
    }

    user.setPassword(passwordEncoder.encode(user.getPassword()));
    user.setName(
        user.getName() == null ? "Anonymous" : user.getName()
    );

    userRepository.save(user);

    return ResponseEntity.ok(
        Map.of("message", "User registered successfully")
    );
}


    // ================= LOGIN =================
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        System.out.println("LOGIN HIT: " + request.getEmail());

        User user = userRepository.findByEmail(request.getEmail())
                .orElse(null);

        if (user == null || !passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Invalid email or password"));
        }
String token = jwtUtil.generateToken(user.getEmail());
                

        return ResponseEntity.ok(Map.of(
                "token", token,
                "email", user.getEmail()
        ));
    }
}
