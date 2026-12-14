package org.example.natdiskbackend.venue.service;

import org.example.natdiskbackend.address.model.Address;
import org.example.natdiskbackend.address.model.City;
import org.example.natdiskbackend.address.repository.AddressRepository;
import org.example.natdiskbackend.address.repository.CityRepository;
import org.example.natdiskbackend.venue.dto.VenueDto;
import org.example.natdiskbackend.venue.model.Venue;
import org.example.natdiskbackend.venue.repository.VenueRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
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

    private City city;
    private Venue existingVenue;

    /**
     * @InjectMocks creates a real VenueService,
     * and passes the three mocks into its constructor.
     * Testing the real service, everything else is fake.
     * Pure unit test.
     */
    @InjectMocks
    private VenueService venueService;

    /**
     * A city and a Venue to work with in the tests
     */
    @BeforeEach
    void setUp() {
        city = new City();
        city.setId(1);
        city.setZip("2100");

        existingVenue = new Venue();
        existingVenue.setName("Vega");
        existingVenue.setCapacity(1000);
        existingVenue.setActive(true);
    }

    /**
     * A valid venue DTO for testing
     *
     * @return
     */
    private VenueDto validDto() {
        VenueDto dto = new VenueDto();
        dto.setName("Vega");
        dto.setCapacity(1500);
        dto.setStreetName("Enghavevej");
        dto.setStreetNumber("40");
        dto.setZip("2100");
        dto.setDescription("Legendarisk spillested på Vesterbro");
        return dto;
    }


    /**
     * Test for rule: name is required
     */
    @Test
    void create_ShouldThrow_WithBlankName() {
        // Arrange: use the valid dto, and break the name
        VenueDto dto = validDto();
        dto.setName("  ");

        // Act + Assert: calling create must throw
        assertThrows(IllegalArgumentException.class,
                () -> venueService.create(dto));

        // Assert: nothing should have been saved
        verify(venueRepository, never()).save(any());
    }

    /**
     * Test for rule: capacity is above 0
     */
    @Test
    void create_ShouldThrow_WithZeroCapacity() {
        // Arrange: use the valid dto, and break the capacity
        VenueDto dto = validDto();
        dto.setCapacity(0);

        // Act + Assert: calling create must throw
        assertThrows(IllegalArgumentException.class,
                () -> venueService.create(dto));

        // Assert: nothing should have been saved
        verify(venueRepository, never()).save(any());
    }

    /**
     * Test for rule: capacity may not be null
     */
    @Test
    void create_ShouldThrow_WithNullCapacity() {
        // Arrange: use the valid dto, and break the capacity
        VenueDto dto = validDto();
        dto.setCapacity(null);

        // Act + Assert: calling create must throw and nothing should have been saved
        assertThrows(IllegalArgumentException.class,
                () -> venueService.create(dto));

        // Assert: nothing should have been saved
        verify(venueRepository, never()).save(any());
    }

    /**
     * Test for rule: venue names must be unique
     */
    @Test
    void create_ShouldThrow_WithDuplicateName() {
        // Arrange: pretend "Vega" already exists in the database
        when(venueRepository.existsByNameIgnoreCase("Vega")).thenReturn(true);

        VenueDto dto = validDto();

        // Act + Assert: it throws and nothing is saved
        assertThrows(IllegalArgumentException.class, () -> venueService.create(dto));
        verify(venueRepository, never()).save(any());
    }

    /**
     * Test for rule: zipcode must exist
     */
    @Test
    void create_ShouldThrow_WithUnknownZip() {
        // Arrange: pretend cityRepository.findByZip cannot find a city with this zip
        when(cityRepository.findByZip("2100")).thenReturn(Optional.empty());

        VenueDto dto = validDto();

        // Act + Assert: it throws and nothing is saved
        assertThrows(IllegalArgumentException.class, () -> venueService.create(dto));
        verify(venueRepository, never()).save(any());
    }

    /**
     * Test for rule: zip is required
     */
    @Test
    void create_ShouldThrow_WithBlankZip() {
        // Arrange: use the valid dto, and break the zip
        VenueDto dto = validDto();
        dto.setZip("");

        // Act + Assert: calling create must throw
        assertThrows(IllegalArgumentException.class, () -> venueService.create(dto));

        // Assert: nothing should have been saved
        verify(venueRepository, never()).save(any());
    }

    @Test
    void create_ShouldSaveActiveVenue_WithValidInput() {
        // Arrange: the zip exists
        City realCity = new City();
        realCity.setId(1);
        realCity.setZip("2100");
        when(cityRepository.findByZip("2100")).thenReturn(Optional.of(realCity));
        when(addressRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        VenueDto dto = validDto();

        // Act
        venueService.create(dto);

        // Assert: catch the Venue that was passed to save, and check it
        ArgumentCaptor<Venue> captor = ArgumentCaptor.forClass(Venue.class);
        verify(venueRepository).save(captor.capture());
        Venue saved = captor.getValue();

        assertEquals("Vega", saved.getName());
        assertEquals(1500, saved.getCapacity());
        assertTrue(saved.isActive());
        assertSame(realCity, saved.getAddress().getCity());
        assertEquals("Legendarisk spillested på Vesterbro", saved.getDescription());
        verify(addressRepository).save(saved.getAddress());
    }

    /**
     * Success case test for getVenuesByActive(true)
     */
    @Test
    void getVenuesByActive_ShouldReturnActiveVenues_WhenActiveIsTrue() {
        Venue vega = new Venue();
        vega.setName("Vega");

        when(venueRepository.findAllByActive(true)).thenReturn(List.of(vega));

        List<Venue> result = venueService.getVenuesByActive(true);

        assertEquals(1, result.size());
        assertEquals("Vega", result.get(0).getName());
    }

    /**
     * Success case test for getVenuesByActive(false)
     */
    @Test
    void getVenuesByActive_ShouldReturnInactiveVenues_WhenActiveIsFalse() {
        Venue vega = new Venue();
        vega.setName("Bartof");

        when(venueRepository.findAllByActive(false)).thenReturn(List.of(vega));

        List<Venue> result = venueService.getVenuesByActive(false);

        assertEquals(1, result.size());
        assertEquals("Bartof", result.get(0).getName());
    }

    @Test
    void readById_ShouldReturnVenue_WhenIdExists() {
        Venue vega = new Venue();
        vega.setName("Vega");

        when(venueRepository.findById(1)).thenReturn(Optional.of(vega));

        Venue result = venueService.getVenueById(1);
        assertSame(vega, result);
    }

    @Test
    void readById_ShouldThrow_WhenIdDoesNotExist() {
        when(venueRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> venueService.getVenueById(99));
    }

    @Test
    void update_ShouldSaveChanges_WhenNameUnchanged() {
        //Arrange already has city and venue in the setup
        when(cityRepository.findByZip("2100")).thenReturn(Optional.of(city));
        when(venueRepository.findById(1)).thenReturn(Optional.of(existingVenue));
        Address existingAddress = new Address("Enghavevej", "40", city);
        when(addressRepository.findFirstByStreetNameIgnoreCaseAndStreetNumberIgnoreCaseAndCity("Enghavevej", "40", city))
                .thenReturn(Optional.of(existingAddress));

        //Act changes capacity from 1000 to 1500
        venueService.update(1, validDto());

        //Assert
        ArgumentCaptor<Venue> captor = ArgumentCaptor.forClass(Venue.class);
        verify(venueRepository).save(captor.capture());
        Venue saved = captor.getValue();

        assertEquals(1500, saved.getCapacity());
        assertTrue(saved.isActive());
        assertSame(existingAddress, saved.getAddress());
        assertEquals(saved.getName(), existingVenue.getName());
        verify(venueRepository, never()).existsByNameIgnoreCase(any());
        verify(addressRepository, never()).save(any());
    }

    @Test
    void update_ShouldThrow_WhenNewNameAlreadyInUse() {
        //Arrange pretending other venue already has name we want to update it to
        when(cityRepository.findByZip("2100")).thenReturn(Optional.of(city));
        when(venueRepository.findById(1)).thenReturn(Optional.of(existingVenue));
        when(venueRepository.existsByNameIgnoreCase("Loppen")).thenReturn(true);

        VenueDto dto = validDto();
        dto.setName("Loppen");

        //Act + Assert
        assertThrows(IllegalArgumentException.class, () -> venueService.update(1, dto));
        verify(venueRepository, never()).save(any());
    }

    @Test
    void update_ShouldThrow_WhenIdDoesNotExist() {
        //Arrange venue with invalid id cannot be updated
        when(cityRepository.findByZip("2100")).thenReturn(Optional.of(city));
        when(venueRepository.findById(99)).thenReturn(Optional.empty());

        //Act+Assert
        assertThrows(IllegalArgumentException.class, () -> venueService.update(99, validDto()));
        verify(venueRepository, never()).save(any());
    }

    @Test
    void update_ShouldCreateAddress_WhenAddressNotFound(){
        //Arrange: Using adress that doesn't exist already
        when(cityRepository.findByZip("2100")).thenReturn(Optional.of(city));
        when(venueRepository.findById(1)).thenReturn(Optional.of(existingVenue));
        when(addressRepository.findFirstByStreetNameIgnoreCaseAndStreetNumberIgnoreCaseAndCity("Enghavevej", "40", city))
                .thenReturn(Optional.empty());
        when(addressRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        //Act
        venueService.update(1, validDto());

        //Asser: a new address was saved
        ArgumentCaptor<Address> captor = ArgumentCaptor.forClass(Address.class);
        verify(addressRepository).save(captor.capture());
        assertEquals("Enghavevej", captor.getValue().getStreetName());
        assertSame(city, captor.getValue().getCity());
    }

    @Test
    void update_ShouldThrow_WithBlankName(){
        VenueDto dto = validDto();
        dto.setName("  ");

        assertThrows(IllegalArgumentException.class, () -> venueService.update(1, dto));
        verify(venueRepository, never()).save(any());
    }

    @Test
    void setActive_ShouldArchiveVenue_WhenActiveIsFalse() {
        Venue vega = new Venue();
        vega.setActive(true);
        when(venueRepository.findById(1)).thenReturn(Optional.of(vega));
        when(venueRepository.save(any(Venue.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Venue result = venueService.setActive(1, false);

        assertFalse(result.isActive());
        verify(venueRepository).save(vega);
    }

    @Test
    void setActive_ShouldThrow_WhenVenueIdIsUnknown() {
        when(venueRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> venueService.setActive(99, false));
        verify(venueRepository, never()).save(any(Venue.class));
    }

}