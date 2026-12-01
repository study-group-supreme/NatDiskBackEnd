package org.example.natdiskbackend.venue;

import org.example.natdiskbackend.address.model.Address;
import org.example.natdiskbackend.address.model.City;
import org.example.natdiskbackend.address.repository.AddressRepository;
import org.example.natdiskbackend.address.repository.CityRepository;
import org.example.natdiskbackend.venue.model.Venue;
import org.example.natdiskbackend.venue.repository.VenueRepository;
import org.example.natdiskbackend.venue.service.VenueService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class InnitDataVenue implements CommandLineRunner {
   private VenueRepository venueRepository;
   private AddressRepository addressRepository;
   private CityRepository cityRepository;

    public InnitDataVenue(VenueRepository venueRepository, AddressRepository addressRepository, CityRepository cityRepository) {
        this.venueRepository = venueRepository;
        this.addressRepository = addressRepository;
        this.cityRepository = cityRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        City city = new City();
        city.setName("Græsted");
        city.setZip("3230");

        cityRepository.save(city);

        Address address = new Address();
        address.setCity(city);
        address.setStreetName("Breddam");
        address.setStreetNumber("3B");
        addressRepository.save(address);


        Venue venue = new Venue();
        venue.setActive(true);
        venue.setAddress(address);
        venue.setCapacity(12);
        venue.setName("testVenue");
        venue.setVenueUrl("www.testVenue.com");
        venueRepository.save(venue);
    }
}
