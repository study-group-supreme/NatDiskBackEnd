package org.example.natdiskbackend.newsletter.service;

import org.example.natdiskbackend.address.model.City;
import org.example.natdiskbackend.address.repository.CityRepository;
import org.example.natdiskbackend.newsletter.DTO.NewsletterReceiverRequest;
import org.example.natdiskbackend.newsletter.model.NewsletterReceiver;
import org.example.natdiskbackend.newsletter.repository.NewsletterReceiverRepository;
import org.springframework.stereotype.Service;

@Service
public class NewsletterReceiverService {
    private NewsletterReceiverRepository newsletterReceiverRepository;
    private CityRepository cityRepository;
    private EmailConfirmationService emailConfirmationService;

    public NewsletterReceiverService(NewsletterReceiverRepository newsletterReceiverRepository, CityRepository cityRepository, EmailConfirmationService emailConfirmationService) {
        this.newsletterReceiverRepository = newsletterReceiverRepository;
        this.cityRepository = cityRepository;
        this.emailConfirmationService = emailConfirmationService;
    }

    public NewsletterReceiver saveReceiver(NewsletterReceiverRequest request) {
        City city = cityRepository.findByZip(request.zip())
                .orElseThrow(() -> new IllegalArgumentException("Ukendt postnummer"));

        NewsletterReceiver receiver = new NewsletterReceiver();
        receiver.setEmail(request.email());
        receiver.setName(request.name());
        receiver.setPhoneNum(request.phone());
        receiver.setCity(city);

        NewsletterReceiver saved = newsletterReceiverRepository.save(receiver);
        emailConfirmationService.sendConfirmation(saved.getEmail());
        return saved;
    }
}
