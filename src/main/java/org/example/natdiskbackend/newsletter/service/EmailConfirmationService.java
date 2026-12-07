package org.example.natdiskbackend.newsletter.service;

import org.example.natdiskbackend.newsletter.repository.NewsletterReceiverRepository;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailConfirmationService {
    private final JavaMailSender mailSender;
    private NewsletterReceiverRepository newsletterReceiverRepository;

    public EmailConfirmationService(JavaMailSender mailSender, NewsletterReceiverRepository newsletterReceiverRepository) {
        this.mailSender = mailSender;
        this.newsletterReceiverRepository = newsletterReceiverRepository;
    }

    public void sendConfirmation(String email) {
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setTo(email);
        mailMessage.setSubject("Velkommen til NatDisk");
        mailMessage.setText("Hej festven, velkommen til Natdisk!\n\n" +
                "Vi har modtaget din tilmelding og ser frem til at sende dig den næste invitation.\n\n" +
                "Bemærk: Tilføj gerne denne e-mailadresse som sikker afsender, så vores mails ikke ryger i dit spamfilter.");
        mailSender.send(mailMessage);
    }
}
