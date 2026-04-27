package com.placement.controller;

import com.placement.model.Offer;
import com.placement.service.PlacementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/offers")
@CrossOrigin(origins = "*")
public class OfferController {

    @Autowired private PlacementService service;

    @PostMapping
    public ResponseEntity<Offer> createOffer(@RequestBody Offer offer) {
        return ResponseEntity.ok(service.createOffer(offer));
    }

    @GetMapping
    public ResponseEntity<List<Offer>> getAllOffers() {
        return ResponseEntity.ok(service.getAllOffers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Offer> getOffer(@PathVariable String id) {
        return ResponseEntity.ok(service.getOfferById(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Offer> updateStatus(@PathVariable String id, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(service.updateOfferStatus(id, body.get("status")));
    }

    @PostMapping("/{id}/decision")
    public ResponseEntity<Map<String, Object>> acceptRejectOffer(@PathVariable String id, @RequestBody Map<String, Boolean> body) {
        return ResponseEntity.ok(service.acceptRejectOffer(id, body.get("accept")));
    }
}
