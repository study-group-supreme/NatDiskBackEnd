package org.example.natdiskbackend.venue.service;

import org.example.natdiskbackend.address.model.City;
import org.example.natdiskbackend.address.repository.AddressRepository;
import org.example.natdiskbackend.address.repository.CityRepository;
import org.example.natdiskbackend.venue.model.Venue;
import org.example.natdiskbackend.venue.repository.VenueRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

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
     * Checks if the input given in the frontend form makes sense.
     * Is it filled in, in range, etc.
     * @param venue
     */
    private void validate(Venue venue) {
        // Check: a name is required
        if (venue.getName() == null || venue.getName().isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        // Check: capacity must be above 0
        if (venue.getCapacity() == null || venue.getCapacity() <= 0) {
            throw new IllegalArgumentException("Capacity must be above 0");
        }
        // Check: address is required
        if (venue.getAddress() == null
                || venue.getAddress().getCity() == null
                || venue.getAddress().getCity().getZip() == null
                || venue.getAddress().getCity().getZip().isBlank()) {
            throw new IllegalArgumentException("Address with zip is required");
        }
        // Check: no duplicate names
        if (venueRepository.existsByNameIgnoreCase(venue.getName())) {
            throw new IllegalArgumentException("A Venue with this name already exists");
        }
    }

    /**
     * Helper to check if a city can be found with the zip, or throw an error.
     * It fetches a city that create() needs to build the address.
     * Alternatively can be written as a lambda like:
     * cityRepository.findByZip(venue.zip).orElseThrow(() -> new IllegalArgumentException("Unknown zip: " + venue.zip));
     * @param venue
     * @return
     */
    private City readCity(Venue venue){
        String zip = venue.getAddress().getCity().getZip();
        Optional<City> foundCity = cityRepository.findByZip(zip);

        if (foundCity.isEmpty()){
            throw new IllegalArgumentException("Unknown zip: " + zip);
        }

        return foundCity.get();
    }

    @Transactional
    public Venue create(Venue venue) {
        validate(venue);
        City city = readCity(venue);

        venue.getAddress().setCity(city);
        addressRepository.save(venue.getAddress());
        venue.setId(null); // JPA's save method needs a null value to generate a new row and id, later a DTO will have this changed
        venue.setActive(true);
        return venueRepository.save(venue);
    }
}
