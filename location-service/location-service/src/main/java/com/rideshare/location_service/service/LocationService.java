package com.rideshare.location_service.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.geo.Circle;
import org.springframework.data.geo.Distance;
import org.springframework.data.geo.GeoResults;
import org.springframework.data.geo.Metrics;
import org.springframework.data.geo.Point;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.rideshare.location_service.dto.DriverLocationRequest;
import com.rideshare.location_service.dto.NearByDriverResponse;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class LocationService {
  private final RedisTemplate<String, String> redisTemplate;
  private static final String DRIVERS_GEO_KEY = "drivers:location";

  public void updateDriverLocation(DriverLocationRequest driverLocationRequest) {
    log.info("updating location of driver: {}", driverLocationRequest.getDriverId());

    Point driverPoint = new Point(driverLocationRequest.getLongitude(), driverLocationRequest.getLatitude());

    Long result = redisTemplate.opsForGeo().add(DRIVERS_GEO_KEY, driverPoint, driverLocationRequest.getDriverId());

    log.info("location updated for driver: {} result: {}", driverLocationRequest.getDriverId(), result);
  }

  public List<NearByDriverResponse> findNearByDrivers(double latitude, double longitude, double radius) {

    log.info("finding drivers near lat: {} long: {} within {}km", latitude, longitude, radius);

    Circle searchArea = new Circle(
        new Point(longitude, latitude),
        new Distance(radius, Metrics.KILOMETERS));

    GeoResults<RedisGeoCommands.GeoLocation<String>> results = redisTemplate.opsForGeo().radius(
        DRIVERS_GEO_KEY,
        searchArea,
        RedisGeoCommands.GeoRadiusCommandArgs.newGeoRadiusArgs()
            .includeDistance()
            .includeCoordinates()
            .sortAscending()
            .limit(10));

    if (results == null || results.getContent() == null) {
      log.warn("No results found from Redis");
      return new ArrayList<>();
    }

    List<NearByDriverResponse> nearByDrivers = new ArrayList<>();

    results.getContent().forEach(result -> {
      RedisGeoCommands.GeoLocation<String> location = result.getContent();

      double distance = result.getDistance() != null
          ? result.getDistance().getValue()
          : 0.0;

      nearByDrivers.add(new NearByDriverResponse(
          location.getName(),
          location.getPoint().getY(),
          location.getPoint().getX(),
          distance));
    });

    log.info("found {} drivers nearby ", nearByDrivers.size());
    return nearByDrivers;
  }

  public void removeDriver(String driverId) {
    log.info("removing driver: {}", driverId);
    redisTemplate.opsForGeo().remove(DRIVERS_GEO_KEY, driverId);
    log.info("driver removed: {}", driverId);
  }
}
