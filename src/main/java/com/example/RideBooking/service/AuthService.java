package com.example.RideBooking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.RideBooking.dto.AuthRequest;
import com.example.RideBooking.dto.AuthResponse;
import com.example.RideBooking.model.User;
import com.example.RideBooking.repository.UserRepository;
import com.example.RideBooking.util.JwtUtil;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private AuthenticationManager authenticationManager;

    public User register(AuthRequest request){
        if(userRepository.findByUsername(request.getUsername()).isPresent()){
            throw new RuntimeException("User already exists");
        }
        User user = new User();
        user.setUsername(request.getUsername());

        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setRole(request.getRole() != null ? request.getRole() : "ROLE_USER");
        return userRepository.save(user);
    }

public AuthResponse login(AuthRequest request){
    authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(
            request.getUsername(), request.getPassword()
        )
    );
    String token = jwtUtil.generateToken(request.getUsername());
    return new AuthResponse(token);
}
}
