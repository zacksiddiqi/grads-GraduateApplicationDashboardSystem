package com.capstoneProject.grads.repository;

import com.capstoneProject.grads.entity.University;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface UniversityRepository extends JpaRepository<University, Integer> {
}
