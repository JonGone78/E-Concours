package com.example.concoursnat.service;

import com.example.concoursnat.dto.ConcoursRequest;
import com.example.concoursnat.dto.ConcoursResponse;
import com.example.concoursnat.entity.Concours;
import com.example.concoursnat.repository.ConcoursRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ConcoursService {

    private final ConcoursRepository concoursRepository;

    // ================================
    // CREATE
    // ================================
    public ConcoursResponse createConcours(ConcoursRequest request) {

        Concours concours = Concours.builder()
                .titre(request.getTitre())
                .description(request.getDescription())
                .dateDebut(String.valueOf(request.getDateDebut()))
                .dateFin(String.valueOf(request.getDateFin()))
                .build();

        Concours saved = concoursRepository.save(concours);

        return mapToResponse(saved);
    }

    // ================================
    // UPDATE
    // ================================
    public ConcoursResponse updateConcours(Long id, ConcoursRequest request) {

        Concours concours = concoursRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Concours non trouvé"));

        concours.setTitre(request.getTitre());
        concours.setDescription(request.getDescription());
        concours.setDateDebut(String.valueOf(request.getDateDebut()));
        concours.setDateFin(String.valueOf(request.getDateFin()));

        Concours updated = concoursRepository.save(concours);

        return mapToResponse(updated);
    }

    // ================================
    // GET ALL
    // ================================
    public List<ConcoursResponse> getAllConcours() {
        return concoursRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ================================
    // GET BY ID
    // ================================
    public ConcoursResponse getConcoursById(Long id) {
        Concours concours = concoursRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Concours non trouvé"));

        return mapToResponse(concours);
    }

    // ================================
    // DELETE
    // ================================
    public void deleteConcours(Long id) {
        Concours concours = concoursRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Concours non trouvé"));

        concoursRepository.delete(concours);
    }

    // ================================
    // MAPPER
    // ================================
    private ConcoursResponse mapToResponse(Concours concours) {
        return ConcoursResponse.builder()
                .id(concours.getId())
                .titre(concours.getTitre())
                .description(concours.getDescription())
                .dateDebut(LocalDate.parse(concours.getDateDebut()))
                .dateFin(LocalDate.parse(concours.getDateFin()))
                .build();
    }
}