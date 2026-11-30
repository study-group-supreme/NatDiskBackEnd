package org.example.natdiskbackend.venue.service;

import org.example.natdiskbackend.address.model.Address;
import org.example.natdiskbackend.address.model.City;
import org.example.natdiskbackend.address.repository.AddressRepository;
import org.example.natdiskbackend.address.repository.CityRepository;
import org.example.natdiskbackend.venue.model.Venue;
import org.example.natdiskbackend.venue.repository.VenueRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @ExtendWith(MockitoExtension.class) switches Mockito on for this class.
 * Without it, the @Mock fields stay null.
 */
@ExtendWith(MockitoExtension.class)
class VenueServiceTest {

    /**
     * @Mock creates a fake repository.
     * It has every method, but each one does nothing,
     * they return null and false etc., until we tell it otherwise with when(...)
     */
    @Mock
    private CityRepository cityRepository;
    @Mock
    private AddressRepository addressRepository;
    @Mock
    private VenueRepository venueRepository;

    /**
     * @InjectMocks creates a real VenueService,
     * and passes the three mocks into its constructor.
     * Testing the real service, everything else is fake.
     * Pure unit test.
     */
    @InjectMocks
    private VenueService venueService;

    private Venue validVenue(){
        City city = new City();
        city.setZip("2100");

        Address address = new Address();
        address.setStreetName("Enghavevej");
        address.setStreetNumber("40");
        address.setCity(city);

        Venue venue = new Venue();
        venue.setName("Vega");
        venue.setCapacity(1500);
        venue.setAddress(address);
        return venue;
    }
}