package org.example.natdiskbackend.venue.service;

import org.example.natdiskbackend.address.repository.AddressRepository;
import org.example.natdiskbackend.address.repository.CityRepository;
import org.example.natdiskbackend.venue.model.Venue;
import org.example.natdiskbackend.venue.repository.VenueRepository;
import org.springframework.stereotype.Service;

@Service
public class VenueService {
    private final CityRepository cityRepository;
    private final AddressRepository addressRepository;
    private final VenueRepository venueRepository;

    public VenueService(
            CityRepository cityRepository,
            AddressRepository addressRepository,
            VenueRepository venueRepository) {
        this.cityRepository = cityRepository;
        this.addressRepository = addressRepository;
        this.venueRepository = venueRepository;
    }

    /**
     * Helper method to run at the start of create(Venue venue)
     * @param venue
     */
    private void validate(Venue venue){
        // Check: a name is required
        if (venue.getName() == null || venue.getName().isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        // Check: no duplicate names
        if (venueRepository.existsByNameIgnoreCase(venue.getName())){
            throw new IllegalArgumentException("A Venue with this name already exists");
        }
        // Check: capacity must be above 0
        if (venue.getCapacity() == null || venue.getCapacity() <= 0) {
            throw new IllegalArgumentException("Capacity must be above 0");
        }
    }

    public Venue create(Venue venue){
        validate(venue);
        return null;
    }
}
