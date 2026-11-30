package org.example.natdiskbackend.pages.service;

import org.example.natdiskbackend.pages.model.TextBlock;
import org.example.natdiskbackend.pages.repository.TextBlockRepository;
import org.springframework.stereotype.Service;

@Service
public class TextBlockService {
    public TextBlockRepository repository;

    public TextBlockService(TextBlockRepository repository) {
        this.repository = repository;
    }

    public TextBlock createTextBlock(TextBlock textBlock) {
        return repository.save(textBlock);
    }
}
