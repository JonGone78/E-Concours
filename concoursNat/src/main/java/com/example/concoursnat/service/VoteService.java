package com.example.concoursnat.service;

import com.example.concoursnat.entity.Participant;
import com.example.concoursnat.entity.Vote;
import com.example.concoursnat.repository.ParticipantRepository;
import com.example.concoursnat.repository.VoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class VoteService {

    private final VoteRepository voteRepository;
    private final ParticipantRepository participantRepository;

    public Vote voter(Long participantId, String ip) {

        Participant participant = participantRepository.findById(participantId)
                .orElseThrow(() -> new RuntimeException("Participant non trouvé"));

        Vote vote = Vote.builder()
                .participant(participant)
                .dateVote(LocalDateTime.now())
                .ipVotant(ip)
                .build();

        return voteRepository.save(vote);
    }

    public long getNombreVotes(Long participantId) {
        return voteRepository.countByParticipantId(participantId);
    }
}
