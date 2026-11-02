package com.capstoneProject.grads.controller;

import com.capstoneProject.grads.entity.ApplicationStatus;
import com.capstoneProject.grads.entity.RouteType;
import com.capstoneProject.grads.entity.University;
import com.capstoneProject.grads.repository.UniversityRepository;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

@ControllerAdvice
public class GlobalModelAttributes {

    private final UniversityRepository universityRepository;

    public GlobalModelAttributes(UniversityRepository universityRepository){
        this.universityRepository = universityRepository;
    }

    @ModelAttribute("universities")
    public List<University> getUniversities(){
        return universityRepository.findAll(Sort.by("name"));
    }

    @ModelAttribute("statuses")
    public ApplicationStatus[] getStatuses(){
        return ApplicationStatus.values();
    }

    @ModelAttribute("routes")
    public RouteType[] getRoutes(){
        return RouteType.values();
    }
}
