package com.klef.ms.sdp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klef.ms.sdp.entity.Candidate;

public interface CandidateRepository
        extends JpaRepository<Candidate, Long>
{
    List<Candidate> findByElectionId(Long electionId);
    boolean existsByUserIdAndElectionId(
            Long userId,
            Long electionId
    );
}
