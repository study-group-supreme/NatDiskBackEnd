package org.example.natdiskbackend.venue.service;

import org.example.natdiskbackend.address.model.Address;
import org.example.natdiskbackend.address.model.City;
import org.example.natdiskbackend.address.repository.AddressRepository;
import org.example.natdiskbackend.address.repository.CityRepository;
import org.example.natdiskbackend.venue.dto.VenueDto;
import org.example.natdiskbackend.venue.model.Venue;
import org.example.natdiskbackend.venue.repository.VenueRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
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
     * Helper method to run at the start of create()
     * Checks if the input given in the frontend form makes sense.
     * Is it filled in, in range, etc.
     *
     * @param
     */
    private void validate(VenueDto dto) {
        // Check: a name is required
        if (dto.getName() == null || dto.getName().isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        // Check: capacity must be above 0
        if (dto.getCapacity() == null || dto.getCapacity() <= 0) {
            throw new IllegalArgumentException("Capacity must be above 0");
        }
        // Check: zip is required
        if (dto.getZip() == null || dto.getZip().isBlank()) {
            throw new IllegalArgumentException("Zip is required");
        }
    }

    private void noDuplicateNames(VenueDto dto){
        // Check: no duplicate names
        if (venueRepository.existsByNameIgnoreCase(dto.getName())) {
            throw new IllegalArgumentException("A Venue with this name already exists");
        }
    }

    /**
     * Helper to check if a city can be found with the zip, or throw an error.
     * It fetches a city that create() needs to build the address.
     * Alternatively can be written as a lambda like:
     * cityRepository.findByZip(zip).orElseThrow(() -> new IllegalArgumentException("Unknown zip: " + zip));
     *
     * @param
     * @return
     */
    private City getCity(String zip) {
        Optional<City> foundCity = cityRepository.findByZip(zip);

        if (foundCity.isEmpty()) {
            throw new IllegalArgumentException("Unknown zip: " + zip);
        }

        return foundCity.get();
    }

    private Address getOrCreateAddress(String streetName, String streetNumber, City city){
        return addressRepository.findFirstByStreetNameIgnoreCaseAndStreetNumberIgnoreCaseAndCity(streetName,streetNumber,city)
                .orElseGet(() -> addressRepository.save(new Address(streetName, streetNumber, city)));

    }

    @Transactional
    public Venue create(VenueDto dto) {
        validate(dto);
        noDuplicateNames(dto);
        City city = getCity(dto.getZip());

        Address address = new Address();
        address.setStreetName(dto.getStreetName());
        address.setStreetNumber(dto.getStreetNumber());
        address.setCity(city);
        addressRepository.save(address);

        Venue venue = new Venue();
        venue.setName(dto.getName());
        venue.setCapacity(dto.getCapacity());
        venue.setVenueUrl(dto.getVenueUrl());
        venue.setAddress(address);
        venue.setDescription(dto.getDescription());
        return venueRepository.save(venue);
    }

    /**
     * Venue has an active flag. I assume all active venues is for the public display.
     * @return
     */
    public List<Venue> getAllActive() {
        return venueRepository.findByActiveTrue();
    }

    public List<Venue> getAllActiveVenues(boolean active) {
        List<Venue> allActiveVenues = venueRepository.findAllByActive(active);
        return allActiveVenues;
    }

    public Venue getVenueById(Integer id) {
        Optional<Venue> foundVenue = venueRepository.findById(id);

        if (foundVenue.isEmpty()) {
            throw new IllegalArgumentException("Unknown venue id: " + id);
        }

        return foundVenue.get();
    }

    @Transactional
    public Venue update(Integer id, VenueDto dto){
        validate(dto);
        String name = dto.getName().trim();
        City city = getCity(dto.getZip());
        Venue venueToUpdate = getVenueById(id);
        if(!venueToUpdate.getName().equalsIgnoreCase(name)){
            noDuplicateNames(dto);
        }
        Address address = getOrCreateAddress(dto.getStreetName(), dto.getStreetNumber(), city);


        venueToUpdate.setName(name);
        venueToUpdate.setAddress(address);
        venueToUpdate.setCapacity(dto.getCapacity());
        venueToUpdate.setDescription(dto.getDescription());
        venueToUpdate.setVenueUrl(dto.getVenueUrl());

        return venueRepository.save(venueToUpdate);



    }
}
