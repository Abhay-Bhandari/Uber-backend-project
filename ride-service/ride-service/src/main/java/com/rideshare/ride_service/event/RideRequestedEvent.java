package com.rideshare.ride_service.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//event published to kafka when a ride is requested 
//matching service will consume this event 
//topic --> ride.requested

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RideRequestedEvent {

  private String rideId;
  private String riderId;

  private double pickupLatitude;
  private double pickupLongitude;
  private String pickupAddress;
  private double dropLatitude;
  private double dropLongitude;
  private String dropAddress;

}
