package org.example.natdiskbackend.address;

import org.example.natdiskbackend.address.model.City;
import org.example.natdiskbackend.address.repository.CityRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(0)
public class InitDataCity implements CommandLineRunner {

    private final CityRepository cityRepository;

    public InitDataCity(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    @Override
    public void run(String... args) {
        createCity("1674", "København V");
        createCity("2100", "København Ø");
        createCity("8000", "Aarhus C");
    }

    private void createCity(String zip, String name) {
        City city = new City();
        city.setZip(zip);
        city.setName(name);
        cityRepository.save(city);
    }
}
