package org.example.natdiskbackend.content_url.repository;

import org.example.natdiskbackend.content_url.model.ContentUrl;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContentUrlRepository extends JpaRepository<ContentUrl, Integer> {
    List<ContentUrl> findByPage_id(Integer pageId);
    List<ContentUrl> findByEvent_id(Integer eventId);
    List<ContentUrl> findByEventType_id(Integer eventTypeId);
    List<ContentUrl> findByVenue_id(Integer venueId);
}
