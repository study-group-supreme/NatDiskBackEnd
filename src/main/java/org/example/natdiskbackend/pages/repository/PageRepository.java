package org.example.natdiskbackend.pages.repository;

import org.example.natdiskbackend.pages.model.Page;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PageRepository extends JpaRepository<Page, Integer> {
}
