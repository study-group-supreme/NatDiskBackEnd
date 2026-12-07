package org.example.natdiskbackend.content_url.controller;

import org.example.natdiskbackend.content_url.service.ContentUrlService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/content")
public class ContentUrlController {

    private final ContentUrlService contentUrlService;

    public ContentUrlController(ContentUrlService contentUrlService) {
        this.contentUrlService = contentUrlService;
    }
}
