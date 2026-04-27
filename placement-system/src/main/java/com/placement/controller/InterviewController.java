package com.placement.controller;

import com.placement.model.Interview;
import com.placement.service.PlacementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/interviews")
@CrossOrigin(origins = "*")
public class InterviewController {

    @Autowired private PlacementService service;

    @PostMapping
    public ResponseEntity<Interview> scheduleInterview(@RequestBody Interview interview) {
        return ResponseEntity.ok(service.scheduleInterview(interview));
    }

    @GetMapping
    public ResponseEntity<List<Interview>> getAllInterviews() {
        return ResponseEntity.ok(service.getAllInterviews());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Interview> getInterview(@PathVariable String id) {
        return ResponseEntity.ok(service.getInterviewById(id));
    }

    @PatchMapping("/{id}/result")
    public ResponseEntity<Interview> updateResult(@PathVariable String id, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(service.updateInterviewResult(id, body.get("result")));
    }

    @PatchMapping("/{id}/feedback")
    public ResponseEntity<Interview> addFeedback(@PathVariable String id, @RequestBody Map<String, Object> body) {
        String feedback = (String) body.get("feedback");
        int rating = Integer.parseInt(body.get("rating").toString());
        return ResponseEntity.ok(service.addInterviewFeedback(id, feedback, rating));
    }
}
