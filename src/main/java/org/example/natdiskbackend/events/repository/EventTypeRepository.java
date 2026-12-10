package org.example.natdiskbackend.events.repository;

import org.example.natdiskbackend.events.model.EventType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventTypeRepository extends JpaRepository<EventType, Integer> {

    boolean existsByTitleIgnoreCase(String title);
    boolean existsByTitleIgnoreCaseAndIdNot(String title, Integer id);
    List<EventType> findByActiveTrue();
}
