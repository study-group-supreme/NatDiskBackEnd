package org.example.natdiskbackend.content_url.repository;

import org.example.natdiskbackend.content_url.model.ContentUrl;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContentUrlRepository extends JpaRepository<ContentUrl, Integer> {
}
