package org.example.natdiskbackend.address.repository;

import org.example.natdiskbackend.address.model.City;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
public interface CityRepository extends JpaRepository<City, Integer> {
    // the admin can be able to find a city by zip, at address creation - so the form can send a zip
    Optional<City> findByZip(String zip);
}
