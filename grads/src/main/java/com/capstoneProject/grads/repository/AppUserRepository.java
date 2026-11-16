package com.capstoneProject.grads.repository;

import com.capstoneProject.grads.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, Integer> {

    //how login page will look up user. Optional implies that a user might not exist
    Optional<AppUser> findByEmail(String email);

    //For Registration purposes. Checks if an email already exists
    boolean existsByEmail(String email);
}
