package org.example.natdiskbackend.pages.repository;

import org.example.natdiskbackend.pages.model.TextBlock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TextBlockRepository extends JpaRepository<TextBlock, Integer>{
    @Override
    Optional<TextBlock> findById(Integer integer);
}
