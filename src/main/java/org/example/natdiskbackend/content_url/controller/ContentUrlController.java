package org.example.natdiskbackend.content_url.controller;

import org.example.natdiskbackend.content_url.dto.ContentUrlDto;
import org.example.natdiskbackend.content_url.model.ContentUrl;
import org.example.natdiskbackend.content_url.service.ContentUrlService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/content")
public class ContentUrlController {

    private final ContentUrlService contentUrlService;

    public ContentUrlController(ContentUrlService contentUrlService) {
        this.contentUrlService = contentUrlService;
    }

    @GetMapping("/event/{id}")
    public ResponseEntity<List<ContentUrl>> getAllContentForEvent(@PathVariable Integer id){
        return ResponseEntity.ok(contentUrlService.getAllContentForEvent(id));
    }

    @GetMapping("/page/{id}")
    public ResponseEntity<List<ContentUrl>> getAllContentForPage(@PathVariable Integer id){
        return ResponseEntity.ok(contentUrlService.getAllContentForPage(id));
    }

    @GetMapping("/event-type/{id}")
    public ResponseEntity<List<ContentUrl>> getAllContentForEventType(@PathVariable Integer id){
        return ResponseEntity.ok(contentUrlService.getAllContentForEventType(id));
    }

    @GetMapping("/venue/{id}")
    public ResponseEntity<List<ContentUrl>> getAllContentForVenue(@PathVariable Integer id){
        return ResponseEntity.ok(contentUrlService.getAllContentForVenue(id));
    }

    @PostMapping
    public ResponseEntity<ContentUrl> create(@RequestBody ContentUrlDto dto){
        ContentUrl created = contentUrlService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id){
        contentUrlService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
