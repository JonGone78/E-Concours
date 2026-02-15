package com.example.concoursnat.controller;

import com.example.concoursnat.entity.Vote;
import com.example.concoursnat.service.VoteService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/votes")
@RequiredArgsConstructor
public class VoteController {

    private final VoteService voteService;

    @PostMapping("/{participantId}")
    public Vote voter(@PathVariable Long participantId,
                      HttpServletRequest request) {

        String ip = request.getRemoteAddr();

        return voteService.voter(participantId, ip);
    }
}
