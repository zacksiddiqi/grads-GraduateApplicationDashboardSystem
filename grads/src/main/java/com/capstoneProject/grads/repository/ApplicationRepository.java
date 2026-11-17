package com.capstoneProject.grads.repository;

import com.capstoneProject.grads.entity.Application;
import com.capstoneProject.grads.entity.ApplicationStatus;
import com.capstoneProject.grads.entity.RouteType;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Integer> {

    long countByStatus(ApplicationStatus status);

    long countByRoute(RouteType route);

    long countByUniversityId(Integer universityId);

    List<Application> findByUniversityId(Integer universityId);

    // open applications by nearest deadline(Deadlines page, and the "next deadline" line)
    List<Application> findByStatusInOrderByDeadlineAsc(List<ApplicationStatus> statuses);
    // everything else (submitted, interview, accepted, rejected), latest first
    List<Application> findByStatusNotInOrderByDeadlineDesc(List<ApplicationStatus> statuses);
    //used to filter out applications that do not belong to the user
    List<Application> findByUserId(Integer userId, Sort id);

}
