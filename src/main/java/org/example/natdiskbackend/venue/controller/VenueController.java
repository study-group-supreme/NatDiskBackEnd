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

    @PostMapping
    public ResponseEntity<Venue> create(@RequestBody VenueDto dto) {
        Venue created = venueService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<Venue>> getVenues(@RequestParam(defaultValue = "true")boolean active) {
        return ResponseEntity.ok(venueService.getVenuesByActive(active));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Venue>
    readVenueById(@PathVariable Integer id) {
        return ResponseEntity.ok(venueService.getVenueById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Venue> updateVenueById(@PathVariable Integer id, @RequestBody VenueDto venueDto){
        Venue updatedVenue = venueService.update(id, venueDto);
        return ResponseEntity.ok(updatedVenue);
    }

    /**
     * PUT /api/venues/3/active?active=false    -> archive
     * PUT /api/venues/3/active?active=true     -> restore
     * @param id
     * @param active
     * @return
     */
    @PutMapping("/{id}/active")
    public ResponseEntity<Venue> setVenueActive(@PathVariable Integer id, @RequestParam boolean active) {
        return ResponseEntity.ok(venueService.setActive(id, active));
    }

}
