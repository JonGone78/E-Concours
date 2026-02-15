package com.example.concoursnat.dto;

import lombok.*;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
public class ConcoursRequest {

    private String titre;
    private String description;
    private LocalDate dateDebut;
    private LocalDate dateFin;

}

