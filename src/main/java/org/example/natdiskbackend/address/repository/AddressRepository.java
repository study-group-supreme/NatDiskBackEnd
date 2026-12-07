package org.example.natdiskbackend.address.repository;

import org.example.natdiskbackend.address.model.Address;
import org.example.natdiskbackend.address.model.City;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AddressRepository extends JpaRepository<Address, Integer> {
    Optional<Address> findFirstByStreetNameIgnoreCaseAndStreetNumberIgnoreCaseAndCity(String streetName, String streetNumber, City city);
}
