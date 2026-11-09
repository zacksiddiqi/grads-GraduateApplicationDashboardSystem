package com.capstoneProject.grads.controller.university;

import com.capstoneProject.grads.entity.University;
import com.capstoneProject.grads.repository.ApplicationRepository;
import com.capstoneProject.grads.repository.UniversityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/universities")
public class UniversityViewController {
    @Autowired
    private UniversityRepository universityRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    @GetMapping("/view")
    public String showUnis(Model model){

        //number of application per Uni, keyed by the uni id
        Map<Integer, Long> countApps = new HashMap<>();
        for (University u : universityRepository.findAll()){
            countApps.put(u.getId(), applicationRepository.countByUniversityId(u.getId()));
        }
        model.addAttribute("countApps", countApps);
        model.addAttribute("activePage", "universities");
        return "universities";
    }

    @GetMapping("/{id}/view")
    public String showUniversityById(@PathVariable Integer id, Model model){
        University university = universityRepository.findById(id).orElse(null);
        if(university == null){
            return "redirect:/universities/view";
        }
        model.addAttribute("university",university);
        model.addAttribute("countApps", applicationRepository.countByUniversityId(id));
        model.addAttribute("applications", applicationRepository.findByUniversityId(id));
        model.addAttribute("activePage", "universities");
        return "university-id-page";
    }

    @PostMapping("/add")
    public String addUni(@RequestParam String name,
                         @RequestParam(required = false) String country,
                         @RequestParam(required = false) String city,
                         @RequestParam(required = false) String programName,
                         @RequestParam(required = false) String programUrl,
                         @RequestParam(required = false) Double tuition){
        if (!name.isBlank()){
            University uni = new University();
            applyFields(uni, name, country, city, programName, programUrl, tuition);
            universityRepository.save(uni);
        }
        return "redirect:/universities/view";
    }

    @PostMapping("/{id}/delete")
    public String deleteUni(@PathVariable Integer id){
        //Cannot delete a university that still has applications
        if (applicationRepository.countByUniversityId(id) > 0){
            return "redirect:/universities/" + id +"/view";
        }
        universityRepository.deleteById(id);
        return "redirect:/universities/view";
    }


    @PostMapping("/{id}/update")
    public String updateUniversity(@PathVariable Integer id,
                                   @RequestParam String name,
                                   @RequestParam(required = false) String country,
                                   @RequestParam(required = false) String city,
                                   @RequestParam(required = false) String programName,
                                   @RequestParam(required = false) String programUrl,
                                   @RequestParam(required = false) Double tuition) {

        University uni = universityRepository.findById(id).orElse(null);
        if (uni == null){
            return "redirect:/universities/view";
        }
        if (!name.isBlank()){
            applyFields(uni, name, country, city, programName, programUrl, tuition);
            universityRepository.save(uni);

        }
        return "redirect:/universities/" + id + "/view";
    }

    //helper method for setting and applying uni fields
    private void applyFields(University uni, String name, String country, String city, String programName, String programUrl, Double tuition){
        uni.setName(name.trim());
        uni.setCountry(cleanIfNull(country));
        uni.setCity(cleanIfNull(city));
        uni.setProgramName(cleanIfNull(programName));
        uni.setProgramUrl(cleanIfNull(programUrl));
        uni.setTuition(tuition == null ? null : java.math.BigDecimal.valueOf(tuition));
    }
    //blank fields become null instead of empty strings in the DB
    private String cleanIfNull(String s){
        return (s == null || s.isBlank() ? null : s.trim());
    }

}
