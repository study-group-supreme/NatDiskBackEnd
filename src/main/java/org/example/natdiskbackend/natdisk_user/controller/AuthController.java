package org.example.natdiskbackend.natdisk_user.controller;

import jakarta.validation.Valid;
import org.example.natdiskbackend.natdisk_user.dto.LoginRequest;
import org.example.natdiskbackend.natdisk_user.dto.RegisterRequest;
import org.example.natdiskbackend.natdisk_user.dto.TokenResponse;
import org.example.natdiskbackend.natdisk_user.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService = authService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public void register(@Valid @RequestBody RegisterRequest registerRequest){
        authService.register(registerRequest);
    }

    @PostMapping("/login")
    public TokenResponse login(@Valid @RequestBody LoginRequest loginRequest){
        return authService.login(loginRequest);
    }
}
