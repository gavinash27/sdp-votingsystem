package com.klef.ms.sdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.ms.sdp.entity.Vote;

@Repository
public interface VoteRepository extends JpaRepository<Vote, Long>
{
    boolean existsByUserIdAndElectionId(Long userId, Long electionId);
}