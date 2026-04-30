package com.janseva.janseva.service;

import com.janseva.janseva.dto.LoginRequest;
import com.janseva.janseva.dto.RegisterRequest;
import com.janseva.janseva.model.User;
import com.janseva.janseva.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    public Map<String, String> register(RegisterRequest req) {
        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(encoder.encode(req.getPassword()));
        user.setRole(User.Role.CITIZEN);
        userRepo.save(user);
        return Map.of("message", "Registered successfully");
    }

    public Map<String, String> login(LoginRequest req) {
        User user = userRepo.findByEmail(req.getEmail())
            .orElseThrow(() -> new RuntimeException("User not found"));
        if (!encoder.matches(req.getPassword(), user.getPassword()))
            throw new RuntimeException("Invalid credentials");
        String token = jwtService.generateToken(user.getEmail());
        return Map.of(
            "token", token,
            "role", "ROLE_" + user.getRole().name(),
            "name", user.getName()
        );
    }
}
