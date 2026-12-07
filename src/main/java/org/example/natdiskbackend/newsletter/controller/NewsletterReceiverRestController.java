package org.example.natdiskbackend.newsletter.controller;

import io.netty.handler.codec.quic.QuicPathEvent;
import jakarta.validation.Valid;
import org.example.natdiskbackend.newsletter.DTO.NewsletterReceiverRequest;
import org.example.natdiskbackend.newsletter.model.NewsletterReceiver;
import org.example.natdiskbackend.newsletter.service.NewsletterReceiverService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/newsletter")
public class NewsletterReceiverRestController {
    private NewsletterReceiverService newsletterReceiverService;

    public NewsletterReceiverRestController(NewsletterReceiverService newsletterReceiverService) {
        this.newsletterReceiverService = newsletterReceiverService;
    }

    @PostMapping("/post")
    public ResponseEntity<NewsletterReceiver> postNewsLetterReceiver(@Valid @RequestBody NewsletterReceiverRequest newsletterReceiver) {
        NewsletterReceiver receiverToBeCreated = newsletterReceiverService.saveReceiver(newsletterReceiver);
        return new ResponseEntity<>(receiverToBeCreated, HttpStatus.CREATED);
    }
}
