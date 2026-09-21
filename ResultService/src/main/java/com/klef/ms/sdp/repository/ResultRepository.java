package com.klef.ms.sdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.ms.sdp.entity.Result;

@Repository
public interface ResultRepository extends JpaRepository<Result, Long>
{
    boolean existsByElectionIdAndCandidateId(Long electionId, Long candidateId);
}