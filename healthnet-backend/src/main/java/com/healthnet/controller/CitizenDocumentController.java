package com.healthnet.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/citizens/{citizenId}/documents")
public class CitizenDocumentController {

    @GetMapping
    @PreAuthorize("hasAnyRole('CITIZEN','ADMIN','COMPLIANCE_OFFICER')")
    public ResponseEntity<Map<String, String>> getDocuments(@PathVariable Long citizenId) {
        return ResponseEntity.ok(Map.of("status", "SUCCESS", "message", "Documents for citizen " + citizenId));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('CITIZEN','ADMIN')")
    public ResponseEntity<Map<String, String>> uploadDocument(@PathVariable Long citizenId, @RequestBody Map<String, Object> documentData) {
        return ResponseEntity.ok(Map.of("status", "SUCCESS", "message", "Document uploaded for citizen " + citizenId));
    }
}
