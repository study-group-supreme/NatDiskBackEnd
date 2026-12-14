package org.example.natdiskbackend.init_data;

import org.example.natdiskbackend.pages.model.Page;
import org.example.natdiskbackend.pages.model.TextBlock;
import org.example.natdiskbackend.pages.repository.PageRepository;
import org.example.natdiskbackend.pages.repository.TextBlockRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class InitDataFaq implements CommandLineRunner {
    private final TextBlockRepository textBlockRepository;
    private final PageRepository pageRepository;

    public InitDataFaq(TextBlockRepository textBlockRepository, PageRepository pageRepository) {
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
        textBlock1.setTitle("Hvad er Natdisk?");
        pageRepository.save(faQ);
        textBlockRepository.save(textBlock1);
        TextBlock textBlock2 = new TextBlock();
        textBlock2.setTitle("Hvor og hvornår afholdes Natdisk?");
        textBlock2.setPage(faQ);
        textBlock2.setText("Natdisk afholder mellem 20 og 25 fester om året. På forskellige lokationer, da vi \n" +
                "ikke ejer vores eget sted. Man modtager pr. mail en invitation (hvis man da har\n" +
                "tilmeldt sig medlemsdatabasen her på siden - pt. 15.000 medlemmer) og i denne\n" +
                "finder man en nærmere beskrivelse af den pågældende fest. Bl.a. evt. musiktema,\n" +
                "lokation + et link til forsalgsbilletter. Man kan evt. også kigge her på siden (under billetter), hvor fester også offentliggøres (dog med forsinkelse).");
        textBlockRepository.save(textBlock2);
        TextBlock textBlock3 = new TextBlock();
        textBlock3.setTitle("Musikstil?");
        textBlock3.setPage(faQ);
        textBlock3.setText("Natdisk er primært bygget op om funk, soul og lidt disco. Selve begrundelsen kan\n" +
                "du evt. læse på siden \"Historien om Natdisk\".\n" +
                "\n" +
                "Men den helt korte udgave:\n" +
                "Mest funk og soul fra slut-70'erne og op, gerne EW&F, Stevie, Aretha, Quincy, JB,\n" +
                "MJ og den slags, masser af Prince og så funky 90'er a la Jamiroquai, etc.\n" +
                "\n" +
                "Se i øvrigt nedenfor med hensyn til Festkoncepter!");
        textBlockRepository.save(textBlock3);
        TextBlock textBlock4 = new TextBlock();
        textBlock4.setTitle("Billetter til Natdisk");
        textBlock4.setPage(faQ);
        textBlock4.setText("Natdiskfesterne bliver næsten altid udsolgt via forsalget. Især kvindebilletterne\n" +
                "forsvinder hurtigt. Man skal derfor reagere forholdsvis hurtigt, når man modtager\n" +
                "invitationen via mail. Når man det ikke, så kan man frekventere facebookgruppen\n" +
                "\"Sælg billetter til Natdisk\" (pt. 6.600 medlemmer), hvor der handles lystigt. \n" +
                "Især i dagene op til den pågældende fest.");
        textBlockRepository.save(textBlock4);
        TextBlock textBlock5 = new TextBlock();
        textBlock5.setTitle("Medlemsdatabase?");
        textBlock5.setPage(faQ);
        textBlock5.setText("Du kan her på siden tilmelde dig vores \"interne\" medlemsdatabase.\n" +
                "Der er pt. 15.000 medlemmer. Når du står her, får du ca. én gang pr. måned en invitation til de(n) næste fester(r), inkl. link til forsalgsbilletter. Det er kun via disse invitationer, man får tilsendt link til billetsalget på en given fest.\n" +
                "Databasen bruges UDELUKKENDE til Natdiskinvitationer og man kan nemt framelde sig, hvis man mister interessen, etc..");
        textBlockRepository.save(textBlock5);

        TextBlock textBlock6 = new TextBlock();
        textBlock6.setTitle("Festkoncepter");
        textBlock6.setPage(faQ);
        textBlock6.setText("Natdisk har i alle årene excelleret i at afholde fester med forskellige musiktemaer. Man skal derfor nøje holde øje med, HVILKET tema en given fest har. Der kan være signifikant forskel. Pt. kan man f.eks. støde på \"Wonderland\", som er de store\n" +
                "fester, hvor der primært spilles kæmpehits.\n" +
                "Men vi opererer også med \"Prince-tributes\", \"90'er fest\", m.fl.\n" +
                "Andre gange kører vi med flere samtidige dansegulve, med hver sin genre.\n" +
                "Der vil normalt være præcis beskrivelse af hvert enkelt fest på billetsalgssiden.\n" +
                "Og så selve den invitation, der sendes ud til hver enkelt fest.\n" +
                "Hvor der også er link til billetforsalg.\n" +
                "\n" +
                "Vi barsler i øvrigt snart med nyt koncept: Natdisk Clubbing");
        textBlockRepository.save(textBlock6);
        TextBlock textBlock7 = new TextBlock();
        textBlock7.setTitle("Kønsopdelte billetter");
        textBlock7.setPage(faQ);
        textBlock7.setText("Vi indførte de kønsopdelte billetter tilbage i 2010, da vi oplevede stor ubalance i kønsfordeling. Dette har tjent os godt, så det bliver vi ved med.\n" +
                "PS. Kort forklaring:\n" +
                "Kvinder bestemmer sig bare hurtigere og så sælges alle billetterne til kvinder. Og når så mændene kommer i omdrejninger, så er der udsolgt. Ufedt. For alle parter.\n");
        textBlockRepository.save(textBlock7);

        TextBlock textBlock8 = new TextBlock();
        textBlock8.setPage(faQ);
        textBlock8.setTitle("Videresalg af billetter\n");
        textBlock8.setText("Hvis man har købt billet(ter) til en fest, så findes der på Facebook en gruppe, udelukkende dedikeret til køb/salg af billetter til Natdiskfester.\n" +
                "Der er pt. 6.600 medlemmer, så der handles lystigt!\n" +
                "Natdisk refunderer ikke købte billetter, men tilbyder ovenstående service.\n" +
                "\n" +
                "Grupper hedder:\n" +
                "Sælg billetter til Natdisk\n");
        textBlockRepository.save(textBlock8);

        TextBlock textBlock9 = new TextBlock();
        textBlock9.setPage(faQ);
        textBlock9.setTitle("Natterend?");
        textBlock9.setText("Der sælges til nogle af festerne \"ekstra-billetter\" fra kl. 23, til en reduceret pris.\n" +
                "Dette bestemmes først på selve aftenen, med udgangspunkt i fremmødte forsalgssolgte gæster. Der meldes normalt ud ca. kl. 22.30 på Facebookgruppen,\n" +
                "om der er Natterend eller ej.");
        textBlockRepository.save(textBlock9);

        TextBlock textBlock10 = new TextBlock();
        textBlock10.setPage(faQ);
        textBlock10.setTitle("Aarhus?");
        textBlock10.setText("Vi afholder også funkfester i Århus. Der sendes invitationer separat til den \"jyske medlemsdatabase\" (fra. 5000 og op).\n" +
                "Tilmeld dig medlemsdatabasen, så sorterer vi pr. postnummer og sørger for at du skrives i den \"jyske\" del. (du må selv lige framelde dig den Københavnske manuelt.\n" +
                "Men det er som sagt meget nemt via en fremsendt invitation)\n" +
                "\n");
        textBlockRepository.save(textBlock10);

        TextBlock textBlock11 = new TextBlock();
        textBlock11.setPage(faQ);
        textBlock11.setTitle("Kontakt");
        textBlock11.setText("Mail: ns@jazzmaster.dk\n" +
                "Telefon: 26 83 93 19");
        textBlockRepository.save(textBlock11);

        Page homePage = new Page();
        homePage.setTitle("homePage");
        TextBlock homepageTextBlock = new TextBlock();
        homepageTextBlock.setPage(homePage);
        homepageTextBlock.setText("Natdisk er et funky sted, hvor vi holder nogle seriøst gode fester og dyrker funk'en i alle dens afskygninger. NATDISK fester er dansefester, hvor voksne (fra 40 år og opad) mødes og fester som var fanden løs. Sved på dansegulvet er et adelsmærke.\n" +
                "\n" +
                "Musikken er primært funk, soul og disco fra 70'erne og op. Earth Wind & Fire, Stevie Wonder, Michael Jackson, Aretha Franklin, Al Jarreau, Jamiroquai, Incognito og i den dur. Nogle gange har festen et specifikt tema, men det står alt sammen i invitationen.\n" +
                "\n" +
                "Vi holder fest flere gange om måneden og på flere forskellige lokationer. Langelinie Pavillonen, Lille Vega, Bartof Station er de foretrukne steder, men vi flytter ofte lidt rundt. Antallet af gæster afhænger af lokationen, men vi går lige fra 225 til 1.000 gæster pr. fest. Det afhænger af lokationen. Hvis du vil inviteres til nogle af disse festbisser, så tilmeld dig medlemsdatabasen via knappen nedenfor. \n" +
                "\n" +
                "Du kan også blive medlem af facebookgruppen, hvor der løbende vil komme opdateringer om billetsalg, og info om festerne. \n" +
                "\n" +
                "Boom crash, see ya...\n" +
                "\n");
        pageRepository.save(homePage);
        textBlockRepository.save(homepageTextBlock);
    }
}