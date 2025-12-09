package com.example.RideBooking.controllers.v1;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.RideBooking.dto.RideResponse;
import com.example.RideBooking.service.RideService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/v1/driver/rides")
public class DriverControllerV1 {
    @Autowired
    private RideService rideService;

    @GetMapping("requests")
    public ResponseEntity<List<RideResponse>> getAllPendingRides() {
        return ResponseEntity.ok(rideService.getAllPendingRides());
    }
    @PostMapping("/{id}/accept")
    public ResponseEntity<RideResponse> acceptRide(@PathVariable String id, @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(rideService.acceptRide(id,userDetails.getUsername()));
    }

    @PostMapping("/{id}/complete")
    public ResponseEntity<RideResponse> completeRide(@PathVariable String id) {
        return ResponseEntity.ok(rideService.completeRide(id));
    }
    
}
