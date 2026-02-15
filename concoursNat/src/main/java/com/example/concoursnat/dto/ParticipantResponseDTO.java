package com.example.concoursnat.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ParticipantResponseDTO {

    private Long id;
    private String nom;
    private String photoUrl;
    private Long nombreVotes;
    private Long concoursId;
}
