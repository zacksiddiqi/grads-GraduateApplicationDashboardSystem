package com.capstoneProject.grads.controller.REST;

import com.capstoneProject.grads.entity.University;
import com.capstoneProject.grads.repository.UniversityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//map string literal endpoint to controller
@RequestMapping("/universities")

public class UniversityController {

    @Autowired
    private UniversityRepository universityRepository;

    //Gets all the Universities in the MariaDB in JSON
    @GetMapping
    public List<University> getAllUnis(){
        return universityRepository.findAll();
    }

    //Gets a University by id in MariaDB in JSON
    @GetMapping("/{id}")
    public University getUniById(@PathVariable Integer id){
        return universityRepository.findById(id).orElse(null);
    }

    //Creates a new University in MariaDB returns
    @PostMapping
    public University creatUni (@RequestBody University university){
        return universityRepository.save(university);
    }
}
