package com.graey.springboot_security.controller;

import com.graey.springboot_security.model.User;
import com.graey.springboot_security.model.dto.AuthRequest;
import com.graey.springboot_security.model.dto.AuthResponse;
import com.graey.springboot_security.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {
        return authService.register(user);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest authRequest) {
        return authService.authenticate(authRequest);
    }
}
