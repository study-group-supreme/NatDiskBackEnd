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

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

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

    /**
     * A valid Venue for testing
     * @return
     */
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

    /**
     * Test for rule: name is required
     */
    @Test
    void create_ShouldThrow_WithBlankName(){
        // Arrange: use the valid venue, and break the name
        Venue venue = validVenue();
        venue.setName("  ");

        // Act + Assert: calling create must throw
        assertThrows(IllegalArgumentException.class,
                () -> venueService.create(venue));

        // Assert: nothing should have been saved
        verify(venueRepository, never()).save(any());
    }

    /**
     * Test for rule: capacity is above 0
     */
    @Test
    void create_ShouldThrow_WithZeroCapacity(){
        // Arrange: use the valid venue, and break the capacity
        Venue venue = validVenue();
        venue.setCapacity(0);

        // Act + Assert: calling create must throw
        assertThrows(IllegalArgumentException.class,
                () -> venueService.create(venue));

        // Assert: nothing should have been saved
        verify(venueRepository, never()).save(any());
    }

    /**
     * Test for rule: capacity may not be null
     */
    @Test
    void create_ShouldThrow_WithNullCapacity(){
        // Arrange: use the valid venue, and break the capacity
        Venue venue = validVenue();
        venue.setCapacity(null);

        // Act + Assert: calling create must throw and nothing should have been saved
        assertThrows(IllegalArgumentException.class,
                () -> venueService.create(venue));

        // Assert: nothing should have been saved
        verify(venueRepository, never()).save(any());
    }

    /**
     * Test for rule: venue names must be unique
     */
    @Test
    void create_ShouldThrow_WithDuplicateName(){
        // Arrange: pretend "Vega" already exists in the database
        when(venueRepository.existsByNameIgnoreCase("Vega")).thenReturn(true);

        Venue venue =  validVenue();

        // Act + Assert: it throws and nothing is saved
        assertThrows(IllegalArgumentException.class, () -> venueService.create(venue));
        verify(venueRepository, never()).save(any());
    }

    /**
     * Test for rule: zipcode must exist
     */
    @Test
    void create_ShouldThrow_WithUnknownZip(){
        // Arrange: pretend cityRepository.findByZip cannot find a city with this zip
        when(cityRepository.findByZip("2100")).thenReturn(Optional.empty());

        Venue venue = validVenue();

        // Act + Assert: it throws and nothing is saved
        assertThrows(IllegalArgumentException.class, () -> venueService.create(venue));
        verify(venueRepository, never()).save(any());
    }

    /**
     * Test for rule: Address is required
     */
    @Test
    void create_ShouldThrow_WithNullAddress(){
        // Arrange: use the valid venue, and break the address
        Venue venue = validVenue();
        venue.setAddress(null);

        // Act + Assert: calling create must throw
        assertThrows(IllegalArgumentException.class,
                () -> venueService.create(venue));

        // Assert: nothing should have been saved
        verify(venueRepository, never()).save(any());
    }

    @Test
    void create_ShouldSaveActiveVenue_WithValidInput() {
        // Arrange: the zip exists, and save returns what it is given
        City realCity = new City();
        realCity.setId(1);
        realCity.setZip("2100");

        when(cityRepository.findByZip("2100")).thenReturn(Optional.of(realCity));

        Venue venue = validVenue();
        venue.setActive(false); // the service must set it to true, new venues are always active
        when(venueRepository.save(venue)).thenReturn(venue);

        // Act
        Venue result = venueService.create(venue);

        // Assert
        assertNotNull(result);
        assertTrue(result.isActive());
        assertSame(realCity, result.getAddress().getCity());
        verify(addressRepository).save(any(Address.class));
    }
}