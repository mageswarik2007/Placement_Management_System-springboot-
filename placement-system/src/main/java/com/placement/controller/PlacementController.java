package com.placement.controller;

import com.placement.model.Placement;
import com.placement.service.PlacementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/placements")
@CrossOrigin(origins = "*")
public class PlacementController {

    @Autowired private PlacementService service;

    @PostMapping
    public ResponseEntity<Placement> registerPlacement(@RequestBody Placement placement) {
        return ResponseEntity.ok(service.registerPlacement(placement));
    }

    @GetMapping
    public ResponseEntity<List<Placement>> getAllPlacements() {
        return ResponseEntity.ok(service.getAllPlacements());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Placement> getPlacement(@PathVariable String id) {
        return ResponseEntity.ok(service.getPlacementById(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Placement> updateStatus(@PathVariable String id, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(service.updatePlacementStatus(id, body.get("status")));
    }

    @GetMapping("/statistics")
    public ResponseEntity<Map<String, Object>> getStatistics() {
        return ResponseEntity.ok(service.getPlacementStatistics());
    }

    @GetMapping("/report/company-wise")
    public ResponseEntity<Map<String, Object>> companyWiseReport() {
        return ResponseEntity.ok(service.generateCompanyWiseReport());
    }

    @GetMapping("/report/student-performance")
    public ResponseEntity<Map<String, Object>> studentPerformanceReport() {
        return ResponseEntity.ok(service.generateStudentPerformanceReport());
    }
}
