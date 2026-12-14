package org.example.natdiskbackend.newsletter.repository;

import org.example.natdiskbackend.newsletter.model.NewsletterReceiver;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NewsletterReceiverRepository extends JpaRepository<NewsletterReceiver, String> {
}
