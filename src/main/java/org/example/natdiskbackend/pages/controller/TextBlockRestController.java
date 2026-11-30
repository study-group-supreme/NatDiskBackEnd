package org.example.natdiskbackend.pages.controller;

import org.example.natdiskbackend.pages.model.TextBlock;
import org.example.natdiskbackend.pages.service.TextBlockService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TextBlockRestController {
    public TextBlockService textBlockService;

    public TextBlockRestController(TextBlockService textBlockService) {
        this.textBlockService = textBlockService;
    }

    @PostMapping("/post")
    public ResponseEntity<TextBlock> postTextBlock(@RequestBody TextBlock textBlock) {
        TextBlock textBlockToBeCreated = textBlockService.createTextBlock(textBlock);
        return new ResponseEntity<>(textBlockToBeCreated, HttpStatus.OK);
    }
}
