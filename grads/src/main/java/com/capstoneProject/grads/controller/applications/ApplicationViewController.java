package com.capstoneProject.grads.controller.applications;


import com.capstoneProject.grads.entity.Application;
import com.capstoneProject.grads.entity.ApplicationStatus;
import com.capstoneProject.grads.entity.RouteType;
import com.capstoneProject.grads.entity.University;
import com.capstoneProject.grads.repository.AppUserRepository;
import com.capstoneProject.grads.repository.ApplicationRepository;
import com.capstoneProject.grads.repository.UniversityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.security.Principal;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/applications")
public class ApplicationViewController {

    private static final List<String> DEFAULT_REQUIREMENTS = List.of(
            "Transcript", "Resume", "Personal Essay", "Recommendation Letters",
            "Passport copy", "Bachelors Curriculum Catalog"
    );

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private UniversityRepository universityRepository;

    @Autowired
    private AppUserRepository appUserRepository;

    //viewing all applications can now be done by going to homepage
    @GetMapping("/view")
    public String goHome(){
//        model.addAttribute("applications", applicationRepository.findAll());
//        model.addAttribute("universities", universityRepository.findAll());
//        model.addAttribute("statuses", ApplicationStatus.values());
//        model.addAttribute("routes", RouteType.values());
//        //ensures a past date cannot be selected by the user
//        model.addAttribute("today", LocalDate.now());
        return "redirect:/";
    }

    @GetMapping("/new")
    public String showNewForm(Model model){
        return form(new Application(), model);
    }

    private String form(Application app, Model model){
        model.addAttribute("activePage", "overview");
        model.addAttribute("app", app);
        model.addAttribute("universities", universityRepository.findAll(Sort.by("name")));
        model.addAttribute("statuses", ApplicationStatus.values() );
        model.addAttribute("routes", RouteType.values());
        return "application-form";

    }

    @PostMapping("/add")
    public String addNewApplication(@RequestParam String universityId,
                                    @RequestParam(required = false) String newName,
                                    @RequestParam(required = false)String newCity,
                                    @RequestParam(required = false) String newCountry,
                                    @RequestParam(required = false) String newProgram,
                                    @RequestParam(required = false) BigDecimal newTuition,
                                    @RequestParam(required = false) ApplicationStatus status,
                                    @RequestParam(required = false) LocalDate deadline,
                                    @RequestParam(required = false) RouteType route,
                                    @RequestParam(required = false) BigDecimal fee,
                                    Principal principal){

        University university;
        if ("new".equals(universityId)) {
            if (newName == null || newName.isBlank()) {
                return "redirect:/applications/new";
            }
            university = new University();
            university.setName(newName);
            university.setCity(newCity);
            university.setCountry(newCountry);
            university.setProgramName(newProgram);
            university.setTuition(newTuition);
            university = universityRepository.save(university);
        } else{
            university = universityRepository.findById(Integer.valueOf(universityId)).orElse(null);
            if (university == null){
                return "redirect:/";
            }
        }

        Application app = new Application();
        app.setUniversity(university);
        app.setUser(appUserRepository.findByEmail(principal.getName()).orElse(null));
        autoApplyFields(app, status, deadline, route, fee);

        applicationRepository.save(app);
        return "redirect:/";
    }

    private void autoApplyFields(Application app, ApplicationStatus status,
                                 LocalDate deadline, RouteType route, BigDecimal fee){
        if (status != null){
            app.setStatus(status);
        }

        app.setDeadline(deadline);
        app.setRoute(route);
        app.setFee(fee);
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Integer id, Model model){
        Application app = applicationRepository.findById(id).orElse(null);
        if (app == null){
            return "redirect:/";
        }
        model.addAttribute("app", app);
        model.addAttribute("statuses", ApplicationStatus.values());
        model.addAttribute("routes", RouteType.values());
        //ensures a past date cannot be selected by the user
        model.addAttribute("today", LocalDate.now());
        return "edit-application";
    }

    @PostMapping("/{id}/update")
    public String updateApplication(@PathVariable Integer id,
                                    @RequestParam(required = false)ApplicationStatus status,
                                    @RequestParam(required = false)LocalDate deadline,
                                    @RequestParam(required = false)RouteType route,
                                    @RequestParam(required = false)BigDecimal fee){
        Application app = applicationRepository.findById(id).orElse(null);
        if (app == null){
            return "redirect:/";
        }
        autoApplyFields(app, status, deadline, route, fee);
        applicationRepository.save(app);
        //mapping the changed values to the setter method
//        app.setStatus(status);
//        app.setDeadline(deadline);
//        app.setRoute(route);
//        if (fee != null){
//            app.setFee(java.math.BigDecimal.valueOf(fee));
//        }

        return "redirect:/";
    }



    @PostMapping("/{id}/delete")
    public String deleteApplication(@PathVariable Integer id){
        Application app = applicationRepository.findById(id).orElse(null);
        if(app != null) {
            University uni = app.getUniversity();
            applicationRepository.delete(app);
            applicationRepository.flush();

            //delete the university if there are no applications left
            if (uni != null && applicationRepository.countByUniversityId(uni.getId()) == 0) {
                universityRepository.delete(uni);
            }
        }
        return "redirect:/";
    }

}
