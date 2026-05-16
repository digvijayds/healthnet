package com.healthnet.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/outbreaks/{outbreakId}/epidemiology-data")
public class EpidemiologyDataController {

    @GetMapping
    @PreAuthorize("hasAnyRole('EPIDEMIOLOGIST','ADMIN')")
    public ResponseEntity<Map<String, String>> getEpiData(@PathVariable Long outbreakId) {
        return ResponseEntity.ok(Map.of("status", "SUCCESS", "message", "Epi data for outbreak " + outbreakId));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('EPIDEMIOLOGIST','ADMIN')")
    public ResponseEntity<Map<String, String>> addEpiData(@PathVariable Long outbreakId, @RequestBody Map<String, Object> data) {
        return ResponseEntity.ok(Map.of("status", "SUCCESS", "message", "Epi data added for outbreak " + outbreakId));
    }
}
