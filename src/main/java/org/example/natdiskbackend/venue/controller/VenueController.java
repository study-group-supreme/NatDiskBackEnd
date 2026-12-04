package org.example.natdiskbackend.venue.controller;

import org.example.natdiskbackend.venue.dto.VenueDto;
import org.example.natdiskbackend.venue.model.Venue;
import org.example.natdiskbackend.venue.service.VenueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/venues")
public class VenueController {
    private final VenueService venueService;

    public VenueController(VenueService venueService) {
        this.venueService = venueService;
    }

    /**
     * A venue has an active flag. This assumes only active ones are publicly displayed.
     * @return
     */
    @GetMapping
    public ResponseEntity<List<Venue>> readAllActive() {
        return ResponseEntity.ok(venueService.readAllActive());
    }

    @PostMapping
    public ResponseEntity<Venue> create(@RequestBody VenueDto dto) {
        Venue created = venueService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * TODO: CLEANUP the /active endpoints
     * @param active
     * @return
     */
    @GetMapping("/{active}")
    public ResponseEntity<List<Venue>> getAllActiveVenues(@PathVariable Boolean active){
        List<Venue> allActiveVenues = venueService.getAllActiveVenues(active);
        return new ResponseEntity<>(allActiveVenues, HttpStatus.OK);
    }

    @GetMapping("/details/{id}")
    public ResponseEntity<Venue>
    readVenueById(@PathVariable Integer id) {
        return ResponseEntity.ok(venueService.readVenueById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Venue> updateVenueById(@PathVariable Integer id, @RequestBody VenueDto venueDto){
        Venue updatedVenue = venueService.update(venueDto, id);
        return ResponseEntity.ok(updatedVenue);
    }
}
