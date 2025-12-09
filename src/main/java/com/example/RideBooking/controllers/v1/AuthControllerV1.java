package com.example.RideBooking.controllers.v1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.RideBooking.dto.AuthRequest;
import com.example.RideBooking.dto.AuthResponse;
import com.example.RideBooking.model.User;
import com.example.RideBooking.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/auth")
public class AuthControllerV1 {
    @Autowired 
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<User> Register(@RequestBody AuthRequest request ) {
        //TODO: process POST request
        
        return ResponseEntity.ok(authService.register(request));
    }
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        //TODO: process POST request
        
        return ResponseEntity.ok(authService.login(request));
    }
    
    
}
