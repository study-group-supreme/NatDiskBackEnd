package org.example.natdiskbackend.newsletter.service;

import org.example.natdiskbackend.newsletter.model.NewsletterReceiver;
import org.example.natdiskbackend.newsletter.repository.NewsletterReceiverRepository;
import org.springframework.stereotype.Service;

@Service
public class NewsletterReceiverService {
    private NewsletterReceiverRepository newsletterReceiverRepository;

    public NewsletterReceiverService(NewsletterReceiverRepository newsletterReceiverRepository) {
        this.newsletterReceiverRepository = newsletterReceiverRepository;
    }

    public NewsletterReceiver saveReceiver(NewsletterReceiver newsletterReceiver) {
        return newsletterReceiverRepository.save(newsletterReceiver);
    }

}
