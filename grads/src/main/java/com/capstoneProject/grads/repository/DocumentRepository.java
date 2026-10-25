package com.capstoneProject.grads.repository;

import com.capstoneProject.grads.entity.Documents;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentRepository extends JpaRepository<Documents, Integer> {
}
