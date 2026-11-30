package org.example.natdiskbackend.natdisk_user.repository;

import org.example.natdiskbackend.natdisk_user.model.NatdiskUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NatdiskUserRepository extends JpaRepository<Integer, NatdiskUser> {
}
