package com.kheirallah.ai_assistant.auth.controller;

import com.kheirallah.ai_assistant.auth.dto.AuthResponse;
import com.kheirallah.ai_assistant.auth.dto.LoginRequest;
import com.kheirallah.ai_assistant.auth.dto.RegisterRequest;
import com.kheirallah.ai_assistant.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    @PostMapping("/register")
    public AuthResponse register(@Valid @RequestBody RegisterRequest request){
        return authService.register(request);
    }
    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request){
        return authService.Login(request);
    }
}
