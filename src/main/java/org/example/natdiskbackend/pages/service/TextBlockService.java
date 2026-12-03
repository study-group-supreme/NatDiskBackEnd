package org.example.natdiskbackend.pages.service;

import jakarta.persistence.EntityNotFoundException;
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
        if (textBlock.getText() == null || textBlock.getText().isBlank())
            throw new IllegalArgumentException("Textblock must contain text");
        return repository.save(textBlock);
    }

    public List<TextBlock> findTextBlocksByPageId(int pageId) {
        return repository.findByPageId(pageId);
    }

    public TextBlock updateTextBlock(int id, TextBlock updated) {
        if (updated.getText() == null || updated.getText().isBlank()) {
            throw new IllegalArgumentException("Textblock must contain text");
        }
        TextBlock existing = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("TextBlock does not exist"));
        if (updated.getTitle() != null) {
            existing.setTitle(updated.getTitle());
        }
        existing.setText(updated.getText());
        return repository.save(existing);
    }

    public void deleteTextblockByTextBlockId(int id) {
        TextBlock textBlockToBeDeleted = repository.findById(id).orElseThrow(() ->
                new EntityNotFoundException("Textblock cound not be found!"));
        repository.delete(textBlockToBeDeleted);
    }
}