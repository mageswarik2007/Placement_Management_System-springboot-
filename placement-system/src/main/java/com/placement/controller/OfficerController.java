package com.placement.controller;

import com.placement.model.PlacementOfficer;
import com.placement.service.PlacementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/officers")
@CrossOrigin(origins = "*")
public class OfficerController {

    @Autowired private PlacementService service;

    @PostMapping
    public ResponseEntity<PlacementOfficer> addOfficer(@RequestBody PlacementOfficer officer) {
        return ResponseEntity.ok(service.addOfficer(officer));
    }

    @GetMapping
    public ResponseEntity<List<PlacementOfficer>> getAllOfficers() {
        return ResponseEntity.ok(service.getAllOfficers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlacementOfficer> getOfficer(@PathVariable String id) {
        return ResponseEntity.ok(service.getOfficerById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlacementOfficer> updateOfficer(@PathVariable String id, @RequestBody PlacementOfficer officer) {
        return ResponseEntity.ok(service.updateOfficer(id, officer));
    }
}
