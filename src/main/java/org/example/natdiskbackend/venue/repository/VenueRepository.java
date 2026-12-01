package org.example.natdiskbackend.venue.repository;

import org.example.natdiskbackend.venue.model.Venue;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VenueRepository extends JpaRepository<Venue, Integer> {
    // this can be used for a duplicate name safeguard in the service, "vega" and "Vega" are the same venue
    boolean existsByNameIgnoreCase(String name);
}
