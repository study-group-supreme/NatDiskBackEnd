package org.example.natdiskbackend.events.repository;

import org.example.natdiskbackend.events.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, Integer> {

    List<Event> findByVenueIdAndStartTimeAfterOrderByStartTimeAsc(Integer venueId, LocalDateTime time);
}
