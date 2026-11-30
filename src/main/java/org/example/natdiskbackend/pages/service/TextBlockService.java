package org.example.natdiskbackend.pages.service;

import org.example.natdiskbackend.pages.model.TextBlock;
import org.example.natdiskbackend.pages.repository.PageRepository;
import org.example.natdiskbackend.pages.repository.TextBlockRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TextBlockService {
    public TextBlockRepository repository;
    public PageRepository pageRepository;

    public TextBlockService(TextBlockRepository repository, PageRepository pageRepository) {
        this.repository = repository;
        this.pageRepository = pageRepository;
    }

    public TextBlock createTextBlock(TextBlock textBlock) {
        return repository.save(textBlock);
    }
    public List<TextBlock> findTextBlocksByPageId(int pageId) {
        return repository.findByPageId(pageId);
    }
}