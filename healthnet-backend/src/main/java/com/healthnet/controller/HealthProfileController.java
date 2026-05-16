package com.healthnet.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/citizens/{citizenId}/health-profile")
public class HealthProfileController {

    @GetMapping
    @PreAuthorize("hasAnyRole('CITIZEN','DOCTOR','ADMIN')")
    public ResponseEntity<Map<String, String>> getHealthProfile(@PathVariable Long citizenId) {
        // Implementation mock
        return ResponseEntity.ok(Map.of("status", "SUCCESS", "message", "Health profile for citizen " + citizenId));
    }

    @PutMapping
    @PreAuthorize("hasAnyRole('CITIZEN','DOCTOR','ADMIN')")
    public ResponseEntity<Map<String, String>> updateHealthProfile(@PathVariable Long citizenId, @RequestBody Map<String, Object> updates) {
        // Implementation mock
        return ResponseEntity.ok(Map.of("status", "SUCCESS", "message", "Health profile updated for citizen " + citizenId));
    }
}
