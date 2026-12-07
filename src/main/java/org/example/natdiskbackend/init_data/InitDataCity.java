package org.example.natdiskbackend.init_data;

import org.example.natdiskbackend.address.model.City;
import org.example.natdiskbackend.address.repository.CityRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.Arrays;

@Component
@Order(0)
public class InitDataCity implements CommandLineRunner {

    private final CityRepository cityRepository;
    private final ObjectMapper objectMapper;

    public InitDataCity(CityRepository cityRepository, ObjectMapper objectMapper) {
        this.cityRepository = cityRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    public void run(String... args) throws Exception {
        if (cityRepository.count() > 0){
            return;
        }

        try(InputStream input = new ClassPathResource("zipcodes.json").getInputStream()){
            City[] cities = objectMapper.readValue(input, City[].class);
            cityRepository.saveAll(Arrays.asList(cities));
        }
    }

}
