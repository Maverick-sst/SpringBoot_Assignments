package com.example.RideBooking.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RideResponse {
    private String rideId;
    private String pickupLocation;
    private String dropLocation;
    private String status;
    private String userId;
    private String driverId;
    private Date createdAt;
    
}
