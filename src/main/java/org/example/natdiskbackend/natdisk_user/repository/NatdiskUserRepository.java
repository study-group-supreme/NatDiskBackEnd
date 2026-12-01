package org.example.natdiskbackend.natdisk_user.repository;

import org.example.natdiskbackend.natdisk_user.model.NatdiskUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NatdiskUserRepository extends JpaRepository<NatdiskUser,Integer> {
}
