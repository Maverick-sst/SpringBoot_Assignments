package com.example.RideBooking.controllers.v1;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.RideBooking.dto.RideRequest;
import com.example.RideBooking.dto.RideResponse;
import com.example.RideBooking.service.RideService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/v1/user/rides")
public class PassengerControllerV1 {
    @Autowired
    private RideService rideService;

    // to raise a ticket to create ride
    @PostMapping
    public ResponseEntity<RideResponse> createRide(@RequestBody RideRequest request,@AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(rideService.createRide(request, userDetails.getUsername()));
    }
    // to get all rides of the user using their userId
    @GetMapping
    public ResponseEntity<List<RideResponse>> getMyRides(@AuthenticationPrincipal UserDetails userDetails){
        return ResponseEntity.ok(rideService.getUserRides(userDetails.getUsername()));
    }
}
