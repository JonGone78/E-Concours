package com.example.concoursnat.controller;

import com.example.concoursnat.dto.ParticipantRequestDTO;
import com.example.concoursnat.dto.ParticipantResponseDTO;
import com.example.concoursnat.entity.Participant;
import com.example.concoursnat.service.ParticipantService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/participants")
@AllArgsConstructor
public class ParticipantController {

    private final ParticipantService participantService;


    // Ajouter participant à un concours
    @PostMapping("/{concoursId}/participants")
    public ResponseEntity<ParticipantResponseDTO> addParticipant(
            @PathVariable Long concoursId,
            @RequestBody ParticipantRequestDTO request) {

        ParticipantResponseDTO response =
                participantService.addParticipant(concoursId, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Voter
    @PostMapping("/{id}/vote")
    public Participant voter(@PathVariable Long id) {
        return participantService.voter(id);
    }

    // Lister participants d’un concours
    @GetMapping("/{concoursId}/participants")
    public List<ParticipantResponseDTO> getParticipants(
            @PathVariable Long concoursId) {

        return participantService.getParticipantsByConcours(concoursId);
    }

}