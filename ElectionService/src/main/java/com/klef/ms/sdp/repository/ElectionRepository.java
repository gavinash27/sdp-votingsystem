package com.klef.ms.sdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.ms.sdp.entity.Election;

@Repository
public interface ElectionRepository
        extends JpaRepository<Election, Long>
{

}
