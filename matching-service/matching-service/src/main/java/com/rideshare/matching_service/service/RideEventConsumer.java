package com.rideshare.matching_service.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.rideshare.matching_service.event.RideRequestEvent;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class RideEventConsumer {

  private final MatchingService matchingService;

  // listen to ride.requested kafka topic
  // triggred every time ride service published a new ride request

  // flow
  // ride servie -> kafka(ride.requested) -> this consumer -> matchingService

  @KafkaListener(topics = "ride.requested", groupId = "matching-service-group")
  public void consumeRideRequestedEvent(RideRequestEvent event) {
    log.info("Received RideRequestEvent: {}", event);
    try {
      matchingService.matchDriverForRide(event);
    } catch (Exception e) {
      log.error("Failed to match driver for ride {}", event.getRideId(), e.getMessage());
    }
  }
}
