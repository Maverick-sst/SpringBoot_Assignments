package com.example.RideBooking.service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.RideBooking.dto.RideRequest;
import com.example.RideBooking.dto.RideResponse;
import com.example.RideBooking.exceptions.NotFoundException;
import com.example.RideBooking.model.Ride;
import com.example.RideBooking.model.User;
import com.example.RideBooking.repository.RideRepository;
import com.example.RideBooking.repository.UserRepository;

@Service
public class RideService {
    @Autowired
    private RideRepository rideRepository;
    @Autowired
    private UserRepository userRepository;

    // create ride
    public RideResponse createRide(RideRequest request, String username) {
        User passenger = userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found"));

        Ride ride = new Ride();
        ride.setPickupLocation(request.getPickupLocation());
        ride.setDropLocation(request.getDropLocation());
        ride.setUserId(passenger.getId());
        ride.setStatus("REQUESTED");
        ride.setCreatedAt(new Date());

        Ride savedRide = rideRepository.save(ride);
        return mapToResponse(savedRide);
    }

    public List<RideResponse> getUserRides(String userId) {
        return rideRepository.findByUserId(userId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<RideResponse> getAllPendingRides() {
        return rideRepository.findByStatus("REQUESTED")
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public RideResponse acceptRide(String rideId, String driverName) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new NotFoundException("Ride not found"));

        if (!"REQUESTED".equals(ride.getStatus())) {
            throw new RuntimeException("Ride is not available");
        }
        User driver = userRepository.findByUsername(driverName)
                .orElseThrow(() -> new NotFoundException("Driver not found"));
        ride.setDriverId(driver.getId());
        ride.setStatus("ACCEPTED");
        Ride updatedRide = rideRepository.save(ride);
        return mapToResponse(updatedRide);
    }

    public RideResponse completeRide(String rideId) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new NotFoundException("Ride not found"));

        ride.setStatus("COMPLETED");
        Ride updatedRide = rideRepository.save(ride);
        return mapToResponse(updatedRide);
    }

    private RideResponse mapToResponse(Ride ride) {
        return new RideResponse(
                ride.getId(),
                ride.getPickupLocation(),
                ride.getDropLocation(),
                ride.getStatus(),
                ride.getUserId(),
                ride.getDriverId(),
                ride.getCreatedAt());
    }

}
