package com.example.concoursnat.controller;

import com.example.concoursnat.dto.ConcoursRequest;
import com.example.concoursnat.dto.ConcoursResponse;
import com.example.concoursnat.entity.Concours;
import com.example.concoursnat.service.ConcoursService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/concours")
@RequiredArgsConstructor
public class ConcoursController {

    private final ConcoursService concoursService;

    @PostMapping
    public ResponseEntity<ConcoursResponse> createConcours(
            @RequestBody ConcoursRequest request) {

        ConcoursResponse response = concoursService.createConcours(request);

        return ResponseEntity.status(201).body(response);
    }

    // ================================
    // UPDATE
    // ================================
    @PutMapping("/{id}")
    public ResponseEntity<ConcoursResponse> updateConcours(
            @PathVariable Long id,
            @RequestBody ConcoursRequest request) {

        return ResponseEntity.ok(
                concoursService.updateConcours(id, request)
        );
    }

    // ================================
    // GET ALL
    // ================================
    @GetMapping
    public ResponseEntity<List<ConcoursResponse>> getAllConcours() {
        return ResponseEntity.ok(concoursService.getAllConcours());
    }

    // ================================
    // GET BY ID
    // ================================
    @GetMapping("/{id}")
    public ResponseEntity<ConcoursResponse> getConcoursById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                concoursService.getConcoursById(id)
        );
    }

    // ================================
    // DELETE
    // ================================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteConcours(
            @PathVariable Long id) {

        concoursService.deleteConcours(id);
        return ResponseEntity.noContent().build();
    }
}
