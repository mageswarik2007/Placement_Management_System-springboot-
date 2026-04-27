package com.placement.controller;

import com.placement.model.Training;
import com.placement.service.PlacementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/trainings")
@CrossOrigin(origins = "*")
public class TrainingController {

    @Autowired private PlacementService service;

    @PostMapping
    public ResponseEntity<Training> addTraining(@RequestBody Training training) {
        return ResponseEntity.ok(service.addTraining(training));
    }

    @GetMapping
    public ResponseEntity<List<Training>> getAllTrainings() {
        return ResponseEntity.ok(service.getAllTrainings());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Training> getTraining(@PathVariable String id) {
        return ResponseEntity.ok(service.getTrainingById(id));
    }

    @PostMapping("/{trainingId}/enroll/{studentId}")
    public ResponseEntity<Training> enrollStudent(@PathVariable String trainingId, @PathVariable String studentId) {
        return ResponseEntity.ok(service.enrollStudentInTraining(trainingId, studentId));
    }
}
