package com.capstoneProject.grads.repository;

import com.capstoneProject.grads.entity.Recommender;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecommenderRepository extends JpaRepository<Recommender, Integer> {
}
