package com.klef.ms.sdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klef.ms.sdp.entity.Vote;

public interface VoteRepository extends JpaRepository<Vote, Long>
{
    boolean existsByUserIdAndElectionId(Long userId, Long electionId);
}
