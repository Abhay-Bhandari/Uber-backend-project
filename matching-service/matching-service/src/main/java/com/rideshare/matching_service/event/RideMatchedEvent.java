package com.rideshare.matching_service.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//event published to kafak topic : ride.matched 
//consumed by ride servie to update ride with assigned driver
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RideMatchedEvent {

  private String rideId;
  private String riderId;
  private String driverId;
  private double driverLatitude;
  private double driverLongitude;
  private double distanceToPickupKm;
}
