package org.example.natdiskbackend.init_data;

import org.example.natdiskbackend.address.model.Address;
import org.example.natdiskbackend.address.model.City;
import org.example.natdiskbackend.address.repository.AddressRepository;
import org.example.natdiskbackend.address.repository.CityRepository;
import org.example.natdiskbackend.events.model.Event;
import org.example.natdiskbackend.events.model.EventType;
import org.example.natdiskbackend.events.repository.EventRepository;
import org.example.natdiskbackend.events.repository.EventTypeRepository;
import org.example.natdiskbackend.venue.model.Venue;
import org.example.natdiskbackend.venue.repository.VenueRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Order(4)
@Component
public class InitDataVenue implements CommandLineRunner {
    private VenueRepository venueRepository;
    private AddressRepository addressRepository;
    private CityRepository cityRepository;
    private EventRepository eventRepository;
    private EventTypeRepository eventTypeRepository;

    public InitDataVenue(VenueRepository venueRepository, AddressRepository addressRepository, CityRepository cityRepository, EventRepository eventRepository, EventTypeRepository eventTypeRepository) {
        this.venueRepository = venueRepository;
        this.addressRepository = addressRepository;
        this.cityRepository = cityRepository;
        this.eventRepository = eventRepository;
        this.eventTypeRepository = eventTypeRepository;
    }

    @Override
    public void run(String... args) throws Exception {
// ---------- ADDRESSES ----------

        Address vegaAddress = new Address();
        vegaAddress.setCity(cityRepository.findByZip("1674").get());
        vegaAddress.setStreetName("Enghavevej");
        vegaAddress.setStreetNumber("40");
        addressRepository.save(vegaAddress);

        Address foodSpaceAddress = new Address();
        foodSpaceAddress.setCity(cityRepository.findByZip("1715").get());
        foodSpaceAddress.setStreetName("Slagtehusgade");
        foodSpaceAddress.setStreetNumber("11");
        addressRepository.save(foodSpaceAddress);

        Address langelinieAddress = new Address();
        langelinieAddress.setCity(cityRepository.findByZip("2100").get());
        langelinieAddress.setStreetName("Langelinie");
        langelinieAddress.setStreetNumber("10");
        addressRepository.save(langelinieAddress);

        Address bartofAddress = new Address();
        bartofAddress.setCity(cityRepository.findByZip("2000").get());
        bartofAddress.setStreetName("Solbjergvej");
        bartofAddress.setStreetNumber("3");
        addressRepository.save(bartofAddress);

        Address banegaardenAddress = new Address();
        banegaardenAddress.setCity(cityRepository.findByZip("2450").get());
        banegaardenAddress.setStreetName("Otto Busses Vej");
        banegaardenAddress.setStreetNumber("45");
        addressRepository.save(banegaardenAddress);

        Address turkisAddress = new Address();
        turkisAddress.setCity(cityRepository.findByZip("8000").get());
        turkisAddress.setStreetName("Vester Allé");
        turkisAddress.setStreetNumber("15");
        addressRepository.save(turkisAddress);

// ---------- VENUES ----------

        Venue lilleVega = new Venue();
        lilleVega.setName("Lille VEGA");
        lilleVega.setCapacity(500);
        lilleVega.setAddress(vegaAddress);
        lilleVega.setVenueUrl("https://vega.dk/events/praktisk-info");
        lilleVega.setDescription("Natdisk stedet of choice når vi har live-band eller der bare skal danses på scenen. "
                + "Vi har haft et gunstigt samarbejde med VEGA i over 5 år, og der er en god grund til at det anses "
                + "som et af Københavns allervigtigste musikalske vartegn");
        lilleVega.setActive(true);
        venueRepository.save(lilleVega);

        Venue foodSpace = new Venue();
        foodSpace.setName("Food Space");
        foodSpace.setCapacity(400);
        foodSpace.setAddress(foodSpaceAddress);
        foodSpace.setVenueUrl("https://foodspace.nu");
        foodSpace.setDescription("Et pulserende venue i hjertet af Kødbyen, med rustikke vibes, masser af charme "
                + "og fantastisk barpersonale");
        foodSpace.setActive(true);
        venueRepository.save(foodSpace);

        Venue langelinie = new Venue();
        langelinie.setName("Langelinie Pavillonen");
        langelinie.setCapacity(1000);
        langelinie.setAddress(langelinieAddress);
        langelinie.setVenueUrl("https://langelinie.dk");
        langelinie.setDescription("Kronjuvelen på Natdisk' festkoncept og stedet hvor vi holder nytårsfest, "
                + "jubilæums-galla og back-to-back sommerfester. Glamourøst, elegant, skidegodt!");
        langelinie.setActive(true);
        venueRepository.save(langelinie);

        Venue bartof = new Venue();
        bartof.setName("Bartof Station");
        bartof.setCapacity(230);
        bartof.setAddress(bartofAddress);
        bartof.setVenueUrl("https://bartofstation.dk/");
        bartof.setDescription("Familiedrevet koncertsted med hyggelig bar, rigeligt med patina og dejlig stemning. "
                + "Når funken skal være ekstra svedig, så finder i os her!");
        bartof.setActive(false);
        venueRepository.save(bartof);

        Venue banegaarden = new Venue();
        banegaarden.setName("Banegaarden");
        banegaarden.setCapacity(450);
        banegaarden.setAddress(banegaardenAddress);
        banegaarden.setVenueUrl("https://www.banegaarden.com/");
        banegaarden.setDescription("Smukfest vibes, lyskæder, en funky oase uden lige. Når sommeren melder sig, "
                + "kan vi garantere et brag af en aften i disse smukke omgivelser!");
        banegaarden.setActive(true);
        venueRepository.save(banegaarden);

        Venue turkis = new Venue();
        turkis.setName("Turkis");
        turkis.setCapacity(300);
        turkis.setAddress(turkisAddress);
        turkis.setVenueUrl("https://www.turkis.nu");
        turkis.setDescription("Når Natdisk krydser landet og spreder funkens lys til det mørke Jylland - så er det "
                + "i disse fløjsbløde omgivelser det foregår. Turkis er et lækkert spillested uden mage, og vi har "
                + "haft et skønt samarbejde med dem siden de første Århus fester startede for mange år siden!");
        turkis.setActive(true);
        venueRepository.save(turkis);
    }
}
