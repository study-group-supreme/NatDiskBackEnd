package org.example.natdiskbackend.pages;

import org.example.natdiskbackend.pages.model.Page;
import org.example.natdiskbackend.pages.model.TextBlock;
import org.example.natdiskbackend.pages.repository.PageRepository;
import org.example.natdiskbackend.pages.repository.TextBlockRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class InnitDataFaq implements CommandLineRunner {
    private final TextBlockRepository textBlockRepository;
    private final PageRepository pageRepository;

    public InnitDataFaq(TextBlockRepository textBlockRepository, PageRepository pageRepository) {
        this.textBlockRepository = textBlockRepository;
        this.pageRepository = pageRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        Page faQ = new Page();
        faQ.setTitle("faQ");
        TextBlock textBlock1 = new TextBlock();
        textBlock1.setSortOrder(1);
        textBlock1.setText("Natdisk er et danse/festefælleskab, hvor hovedtrykket ligger på funk, soul og disco fra slut 70'erne og opefter. Vi afholder ca. 20-25 fester henover året, ofte på\n" +
                "forskellige venues. Der er ingen aldersgrænse, men på grund af det valgte musikrepertoire, så er der næsten kun voksne på 40+ (og helt op i 60'erne).\n" +
                "Det er voksne der fester og de gør det grundigt!\n" +
                "\n" +
                "Natdisk er en familiedrevet virksomhed og vi har i samlet flok snart afholdt\n" +
                "Natdiskfester siden 2009. Det er vores hjertebarn.");
        textBlock1.setPage(faQ);
        textBlock1.setTitle("Hvad er Natdisk");
        pageRepository.save(faQ);
        textBlockRepository.save(textBlock1);
    }
}