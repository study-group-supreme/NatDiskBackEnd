package org.example.natdiskbackend.venue.controller;

import org.example.natdiskbackend.venue.dto.CreateVenueDto;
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
    public ResponseEntity<Venue> create(@RequestBody CreateVenueDto dto) {
        Venue created = venueService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    @GetMapping("/{active}")
    public ResponseEntity<List<Venue>> getAllActiveVenues(@PathVariable Boolean active){
        List<Venue> allActiveVenues = venueService.getAllActiveVenues(active);
        return new ResponseEntity<>(allActiveVenues, HttpStatus.OK);
    }
}
