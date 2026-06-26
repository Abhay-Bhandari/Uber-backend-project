package com.rideshare.ride_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rideshare.ride_service.model.Ride;

@Repository
public interface RideRepository extends JpaRepository<Ride, String> {

  List<Ride> findByRiderIdOrderByCreatedAtDesc(String riderId);
}