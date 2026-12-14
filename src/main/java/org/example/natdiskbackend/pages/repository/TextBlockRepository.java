package org.example.natdiskbackend.pages.repository;

import org.example.natdiskbackend.pages.model.TextBlock;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TextBlockRepository extends JpaRepository<TextBlock, Integer> {
    List<TextBlock> findByPageId(int pageId);
}