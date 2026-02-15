package com.example.concoursnat.repository;

import com.example.concoursnat.entity.Vote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VoteRepository extends JpaRepository<Vote, Long> {
    long countByParticipantId(Long participantId);
}
