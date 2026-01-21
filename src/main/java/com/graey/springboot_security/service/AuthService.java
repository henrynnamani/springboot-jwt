package com.graey.springboot_security.service;

import com.graey.springboot_security.config.SecurityConfig;
import com.graey.springboot_security.model.User;
import com.graey.springboot_security.model.dto.AuthRequest;
import com.graey.springboot_security.model.dto.AuthResponse;
import com.graey.springboot_security.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    private final PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepo userRepo;

    public ResponseEntity<AuthResponse> authenticate(AuthRequest authRequest) {
        var token = new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword());

        System.out.println(token);

        Authentication authentication = authenticationManager.authenticate(token);

        System.out.println(authentication.isAuthenticated());

        String jwtToken = jwtService.generateToken(authentication);
        Long expiresAt = jwtService.extractExpirationTime(jwtToken);

        System.out.println("I got here");

        AuthResponse response = new AuthResponse();
        response.setJwtToken(jwtToken);
        response.setName(authentication.getName());
        response.setExpiresAt(expiresAt);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    public ResponseEntity<User> register(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return new ResponseEntity<>(userRepo.save(user), HttpStatus.CREATED);
    }
}
