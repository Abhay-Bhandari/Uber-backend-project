package com.rideshare.matching_service.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//event consumed from kafka topic ride.requested
//published by ride service wehan a rider request a ride 

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RideRequestEvent {

  private String riderId;
  private String rideId;
  private double pickupLatitude;
  private double pickupLongitude;
  private String pickupAddress;
  private double dropLatitude;
  private double dropLongitude;
  private String dropAddress;

}
