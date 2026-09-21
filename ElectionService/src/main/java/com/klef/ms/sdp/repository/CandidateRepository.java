package com.klef.ms.sdp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.ms.sdp.entity.Candidate;

@Repository
public interface CandidateRepository
        extends JpaRepository<Candidate, Long>
{
    List<Candidate> findByElectionId(Long electionId);
}
