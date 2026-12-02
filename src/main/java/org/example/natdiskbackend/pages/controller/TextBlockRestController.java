package org.example.natdiskbackend.pages.controller;

import org.example.natdiskbackend.pages.model.Page;
import org.example.natdiskbackend.pages.model.TextBlock;
import org.example.natdiskbackend.pages.service.TextBlockService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/textblock")
public class TextBlockRestController {
    public TextBlockService textBlockService;

    public TextBlockRestController(TextBlockService textBlockService) {
        this.textBlockService = textBlockService;
    }

    @PostMapping("/post")
    public ResponseEntity<TextBlock> postTextBlock(@RequestBody TextBlock textBlock) {
        TextBlock textBlockToBeCreated = textBlockService.createTextBlock(textBlock);
        return new ResponseEntity<>(textBlockToBeCreated, HttpStatus.CREATED);
    }

    @GetMapping("/get")
    public ResponseEntity<List<TextBlock>> getTextBlocksByPageId(@RequestParam int pageId) {
        List<TextBlock> textBlocks = textBlockService.findTextBlocksByPageId(pageId);
        return new ResponseEntity<>(textBlocks, HttpStatus.OK);
    }

    @PutMapping("/put/{id}")
    public ResponseEntity<TextBlock> putTextBlock(@PathVariable int id, @RequestBody TextBlock body) {
        TextBlock textBlockToBeUpdated = textBlockService.updateTextBlock(id, body);
        return new ResponseEntity<>(textBlockToBeUpdated, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteTextblock(@PathVariable int id) {
        textBlockService.deleteTextblockByTextBlockId(id);
    }
}
