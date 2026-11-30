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

    public Venue create(Venue venue){
        // Rule: a name is required
        if (venue.getName() == null || venue.getName().isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        return null;
    }
}
