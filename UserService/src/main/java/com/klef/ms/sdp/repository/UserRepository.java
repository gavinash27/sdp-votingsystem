package com.klef.ms.sdp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klef.ms.sdp.entity.User;

public interface UserRepository extends JpaRepository<User, Long> 
{
    Optional<User> findByEmailAndPassword(String email,String Password);

    Optional<User> findByEmail(String email);
}
