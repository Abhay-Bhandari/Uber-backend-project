package com.rideshare.matching_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class NearByDriverResponse {
  private String driverId;
  private double latitude;
  private double longitude;
  private double distanceInKm;
}
