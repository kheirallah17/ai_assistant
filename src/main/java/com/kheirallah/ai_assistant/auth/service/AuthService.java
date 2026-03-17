package com.kheirallah.ai_assistant.auth.service;

import com.kheirallah.ai_assistant.auth.dto.AuthResponse;
import com.kheirallah.ai_assistant.auth.dto.LoginRequest;
import com.kheirallah.ai_assistant.auth.dto.RegisterRequest;
import com.kheirallah.ai_assistant.auth.entity.User;
import com.kheirallah.ai_assistant.auth.repository.UserRepository;
import com.kheirallah.ai_assistant.security.JwtSecurity;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final JwtSecurity jwtSecurity;
    public AuthResponse register (RegisterRequest registerRequest){
        if (userRepository.existsByEmail(registerRequest.getEmail()))
                throw new RuntimeException("Email already exists ");
        User user = User.builder()
                .fullName(registerRequest.getFullName())
                .email(registerRequest.getEmail())
                .passwordHash(passwordEncoder.encode(registerRequest.getPassword()))
                .isActive(true)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        userRepository.save(user);
        return new AuthResponse("User registered successfully");
    }
    public AuthResponse Login (LoginRequest loginRequest){
        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));
        boolean passwordMatches = passwordEncoder.matches(
                loginRequest.getPassword(),
                user.getPasswordHash()
        );
        if (!passwordMatches) {
            throw new RuntimeException("Invalid email or password");
        }
        String token = jwtSecurity.generateToken(user.getEmail());
        return new AuthResponse(token);
    }
}
