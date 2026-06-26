package com.rideshare.matching_service.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.rideshare.matching_service.dto.NearByDriverResponse;

@FeignClient(name = "location-service", url = "${location-service.url}")
public interface LocationServiceClient {

  @GetMapping("/api/v1/locations/drivers/nearby")
  List<NearByDriverResponse> getNearByDrivers(
      @RequestParam("latitude") double latitude,
      @RequestParam("longitude") double longitude,
      @RequestParam("radiusInKm") double radiusInKm);
}
