package org.example.natdiskbackend.pages.repository;

import org.example.natdiskbackend.pages.model.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PageRepository extends JpaRepository<Page, Integer> {
    Optional<Page> findBySlug(String slug);
}
