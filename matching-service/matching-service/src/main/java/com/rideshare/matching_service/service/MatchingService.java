package com.rideshare.matching_service.service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.rideshare.matching_service.client.LocationServiceClient;
import com.rideshare.matching_service.dto.NearByDriverResponse;
import com.rideshare.matching_service.event.RideMatchedEvent;
import com.rideshare.matching_service.event.RideRequestEvent;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class MatchingService {

  private final LocationServiceClient locationServiceClient;
  private final KafkaTemplate<String, RideMatchedEvent> kafkaTemplate;

  private static final String RIDE_MATCHED_TOPIC = "ride.matched";
  private static final double DEFAULT_SEARCH_RADIUS_KM = 5.0;

  // MAIN MAtching algo
  // called when riderequestedevent is consumed from kafak
  // @param event

  // steps
  // 1. ask locaion service for nearby drivers

  public void matchDriverForRide(RideRequestEvent event) {
    List<NearByDriverResponse> nearByDrivers = locationServiceClient.getNearByDrivers(event.getPickupLatitude(),
        event.getPickupLongitude(), DEFAULT_SEARCH_RADIUS_KM);

    if (nearByDrivers.isEmpty()) {
      log.warn("No drivers found for ride {}", event.getRideId());
      return;
    }

    Optional<NearByDriverResponse> bestDriver = findBestDriver(nearByDrivers);

    if (bestDriver.isEmpty()) {
      log.warn("No suitable driver found for ride {}", event.getRideId());
      return;
    }

    NearByDriverResponse assignedDriver = bestDriver.get();

    RideMatchedEvent matchedEvent = new RideMatchedEvent(event.getRideId(), event.getRiderId(),
        assignedDriver.getDriverId(), assignedDriver.getLatitude(), assignedDriver.getLongitude(),
        assignedDriver.getDistanceInKm());

    kafkaTemplate.send(RIDE_MATCHED_TOPIC, event.getRideId(), matchedEvent);

  }

  // driver scoring algo

  // distance : 70%
  // rating: 30%

  // score = (1/ distance) * distanceWeight + rating * ratingWeight

  private Optional<NearByDriverResponse> findBestDriver(List<NearByDriverResponse> drivers) {
    double distanceWeight = 0.7;
    double ratingWeight = 0.3;

    return drivers.stream().max(Comparator.comparingDouble(driver -> {
      double distanceScore = 1.0 / (driver.getDistanceInKm() + 0.1);
      // simulate rating between 4.0 and 5.0
      // in production : fetch from driver and service
      double simulatedRating = 4.0 + Math.random();

      return (distanceScore * distanceWeight) + (simulatedRating * ratingWeight);
    }));
  }

}
