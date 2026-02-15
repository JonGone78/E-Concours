package com.example.concoursnat.service;

import com.example.concoursnat.dto.ParticipantRequestDTO;
import com.example.concoursnat.dto.ParticipantResponseDTO;
import com.example.concoursnat.entity.Concours;
import com.example.concoursnat.entity.Participant;
import com.example.concoursnat.repository.ConcoursRepository;
import com.example.concoursnat.repository.ParticipantRepository;
import com.example.concoursnat.repository.VoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParticipantService {

    private final ParticipantRepository participantRepository;
    private final ConcoursRepository concoursRepository;
    private final VoteRepository voteRepository;

    public ParticipantService(ParticipantRepository participantRepository, ConcoursRepository concoursRepository, VoteRepository voteRepository) {
        this.participantRepository = participantRepository;
        this.concoursRepository = concoursRepository;
        this.voteRepository = voteRepository;
    }

    // Ajouter un participant à un concours
    public ParticipantResponseDTO addParticipant(Long concoursId,
                                                 ParticipantRequestDTO request) {

        Concours concours = concoursRepository.findById(concoursId)
                .orElseThrow(() -> new RuntimeException("Concours non trouvé"));

        Participant participant = Participant.builder()
                .nom(request.getNom())
                .photo(request.getPhotoUrl())
                .nombreVotes(0L)
                .concours(concours)
                .build();

        Participant saved = participantRepository.save(participant);

        return ParticipantResponseDTO.builder()
                .id(saved.getId())
                .nom(saved.getNom())
                .photoUrl(saved.getPhoto())
                .nombreVotes(saved.getNombreVotes())
                .concoursId(concours.getId())
                .build();
    }


    // Voter pour un participant
    public Participant voter(Long participantId) {
        Participant participant = participantRepository.findById(participantId)
                .orElseThrow(() -> new RuntimeException("Participant non trouvé"));

        participant.setNombreVotes(participant.getNombreVotes() + 1);

        return participantRepository.save(participant);
    }

    // Lister participants d’un concours
    public List<ParticipantResponseDTO> getParticipantsByConcours(Long concoursId) {

        // Vérifier que le concours existe
        concoursRepository.findById(concoursId)
                .orElseThrow(() -> new RuntimeException("Concours non trouvé"));

        List<Participant> participants =
                participantRepository.findByConcoursId(concoursId);

        return participants.stream()
                .map(participant -> ParticipantResponseDTO.builder()
                        .id(participant.getId())
                        .nom(participant.getNom())
                        .photoUrl(participant.getPhoto())
                        .nombreVotes(voteRepository.countByParticipantId(participant.getId()))
                        .concoursId(concoursId)
                        .build()
                )
                .toList();
    }

}
