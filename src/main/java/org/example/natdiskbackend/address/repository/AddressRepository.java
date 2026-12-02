package org.example.natdiskbackend.address.repository;

import org.example.natdiskbackend.address.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Integer> {
}
