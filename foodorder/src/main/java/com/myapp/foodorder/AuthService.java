package com.myapp.foodorder;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private UserRepository UserRepository;
    private PasswordEncoder passwordEncoder;
    private JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository, JwtUtil jwtUtil, PasswordEncoder passwordEncoder) {
        this.UserRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    public String register(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("USER");
        UserRepository.save(user);
        return "user created successfully";
    }

    public String login(User user) {
        User existing = UserRepository.findByUsername(user.getUsername()).orElseThrow(() -> new RuntimeException("user not found"));
        if (!passwordEncoder.matches(user.getPassword(), existing.getPassword())) {
            return "Invalid password";
        }
        return jwtUtil.generateToken(existing.getUsername());
    }
}