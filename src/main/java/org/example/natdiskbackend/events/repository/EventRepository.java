package org.example.natdiskbackend.events.repository;

import org.example.natdiskbackend.events.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Integer> {
}
