package com.klef.ms.sdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klef.ms.sdp.entity.Result;

public interface ResultRepository extends JpaRepository<Result, Long>
{
    boolean existsByElectionIdAndCandidateId(Long electionId, Long candidateId);
}
