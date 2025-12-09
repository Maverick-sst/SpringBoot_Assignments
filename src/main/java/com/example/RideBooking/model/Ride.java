package com.example.RideBooking.model;
import java.util.Date;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.NoArgsConstructor;

@Document(collection = "rides")
@NoArgsConstructor
public class Ride {
    @Id
    private String id;
    private String userId;  // fk passenger
    private String driverId; // fk Driver
    private String pickupLocation;
    private String dropLocation;
    private String status;
    private Date createdAt;

    public Ride(String id, String userId, String driverId, String pickupLocation,String dropLocation, String status, Date createdAt){
        this.id=id;
        this.userId=userId;
        this.driverId=driverId;
        this.pickupLocation=pickupLocation;
        this.dropLocation=dropLocation;
        this.status=status;
        this.createdAt=createdAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getDriverId() {
        return driverId;
    }

    public void setDriverId(String driverId) {
        this.driverId = driverId;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public String getDropLocation() {
        return dropLocation;
    }

    public void setDropLocation(String dropLocation) {
        this.dropLocation = dropLocation;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

}
